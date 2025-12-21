package common.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebInitParam;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

@WebServlet(
    description = "*.up 요청을 처리하는 FrontController",
    urlPatterns = { "*.up" },
    initParams = {
        @WebInitParam(
            name = "propertyConfig",
            value = "/WEB-INF/Command.properties",
            description = "URI와 Controller 매핑 정보"
        )
    }
)
public class FrontController extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private Map<String, Object> cmdMap = new HashMap<>();

    @Override
    public void init(ServletConfig config) throws ServletException {

    	super.init(config); 
    	
        FileInputStream fis = null;

        try {
            // 1️⃣ init-param 값 (/WEB-INF/Command.properties)
            String propsPath = config.getInitParameter("propertyConfig");

            // 2️⃣ 실제 배포 경로로 변환 (Tomcat 기준)
            String realPath = getServletContext().getRealPath(propsPath);

            // 3️⃣ 파일 읽기
            fis = new FileInputStream(realPath);

            Properties pr = new Properties();
            pr.load(fis);

            Enumeration<Object> en = pr.keys();

            while (en.hasMoreElements()) {
                String key = (String) en.nextElement();
                String className = pr.getProperty(key).trim();

                Class<?> cls = Class.forName(className);
                Constructor<?> constructor = cls.getDeclaredConstructor();
                Object controller = constructor.newInstance();

                cmdMap.put(key, controller);
            }

            System.out.println(">>> FrontController 초기화 완료, 매핑 개수 : " + cmdMap.size());

        } catch (Exception e) {
            System.out.println("❌ FrontController 초기화 실패");
            e.printStackTrace();
        } finally {
            try {
                if (fis != null) fis.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String uri = request.getRequestURI();
        String key = uri.substring(request.getContextPath().length());

        AbstractController action = (AbstractController) cmdMap.get(key);

        if (action == null) {
            System.out.println(">>> " + key + " 은 매핑된 컨트롤러가 없습니다.");
            return;
        }

        try {
            action.execute(request, response);

            if (!action.isRedirect()) {
                if (action.getViewPage() != null) {
                    RequestDispatcher dispatcher =
                            request.getRequestDispatcher(action.getViewPage());
                    dispatcher.forward(request, response);
                }
            } else {
                if (action.getViewPage() != null) {
                    response.sendRedirect(action.getViewPage());
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}

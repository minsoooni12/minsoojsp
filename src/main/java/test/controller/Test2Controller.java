package test.controller;

import common.controller.AbstractController;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class Test2Controller extends AbstractController {

	// 원래는 기본생성자가 생략되어져 있는데 우리는 확인차 기본생성자를 만들어 보겠다.
	public Test2Controller() {
	//	System.out.println("### 확인용 Test2Controller 클래스 생성자 호출함 ###");
	}
	
	@Override
	public void execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
	//	System.out.println("### 확인용 Test2Controller 클래스 execute(request, response) 메서드 호출함 ###");
		
		super.setRedirect(true);
		super.setViewPage(request.getContextPath()+"/test1.up");
	}

	
}









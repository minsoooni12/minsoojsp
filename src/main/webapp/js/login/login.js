
$(function(){
	
	$('button#btnSubmit').click(e=>{
	//	goLogin_Cookies();      // 로그인 처리(아이디 저장은 Cookie 를 사용함)
		goLogin_LocalStorage(); // 로그인 처리(아이디 저장은 LocalStorage 를 사용함)
	});
	
 //	$('input#loginPwd').bind('keydown', e=>{});
	$('input#loginPwd').keydown(e=>{
		if(e.keyCode == 13) { // 암호입력란에 엔터를 했을 경우 
		// goLogin_Cookies();      // 로그인 처리(아이디 저장은 Cookie 를 사용함)
	       goLogin_LocalStorage(); // 로그인 처리(아이디 저장은 LocalStorage 를 사용함)
		}
	});
	
});// end of $(function(){})---------------------------


// Function Declaration

// === 로그인 처리 함수(아이디 저장은 Cookie 를 사용함) === //
function goLogin_Cookies(){
	
	if( $('input#loginUserid').val().trim() == "" ) {
		alert("아이디를 입력하세요!!");
		$('input#loginUserid').val("").focus();
		return; // goLogin_Cookies() 함수 종료
	}
	
	if( $('input#loginPwd').val().trim() == "" ) {
		alert("암호를 입력하세요!!");
		$('input#loginPwd').val("").focus();
		return; // goLogin_Cookies() 함수 종료
	}
	
	const frm = document.loginFrm;
	frm.submit();
	
}// end of function goLogin_Cookies()-------------


// === 로그인 처리 함수(아이디 저장은 LocalStorage 를 사용함) === //
function goLogin_LocalStorage(){
	
    if( $('input#loginUserid').val().trim() == "" ) {
		alert("아이디를 입력하세요!!");
		$('input#loginUserid').val("").focus();
		return; // goLogin_Cookies() 함수 종료
	}
	
	if( $('input#loginPwd').val().trim() == "" ) {
		alert("암호를 입력하세요!!");
		$('input#loginPwd').val("").focus();
		return; // goLogin_Cookies() 함수 종료
	}
	
	if( $('input:checkbox[id="saveid"]').prop("checked") ) {
		// "아이디저장" 체크박스에 체크가 되어진 경우로 로그인 한 경우
		
		localStorage.setItem('saveid', $('input#loginUserid').val());
	}
	else {
		// "아이디저장" 체크박스에 체크가 해제되어진 경우로 로그인 한 경우
		localStorage.removeItem('saveid');
	}
	
	const frm = document.loginFrm;
	frm.submit();	
	
}// end of function goLogin_LocalStorage()-------------



// === 로그아웃 처리 함수 === //
function goLogOut(ctx_Path) {
	
	// 로그아웃을 처리해주는 페이지로 이동
 //	location.href=ctx_Path+"/login/logout.up";
 // 또는
    location.href=`${ctx_Path}/login/logout.up`;	
}// end of function goLogOut()------------------























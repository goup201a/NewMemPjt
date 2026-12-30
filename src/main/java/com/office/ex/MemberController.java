package com.office.ex;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("*.mem")
public class MemberController extends HttpServlet {
       
    public MemberController() {
        super();
    }
    
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		// request.getRequestURL(); // http://localhost:8090/NewMemPjt/signup_form.mem
		
		String requestURI = request.getRequestURI(); // /NewMemPjt/signup_form.mem
		String contextPath = request.getContextPath(); // /NewMemPjt
		String command = requestURI.substring(contextPath.length()); // /signup_form.mem
		String nextPage = "";
		
		MemberService memberService =
				new MemberService();
		
		switch (command) {
		case "/signup_form.mem": // 회원가입 양식
			
			nextPage = "signup_form.jsp";
			
			break;
			
		case "/signup_confirm.mem": // 회원가입 확인
			
			nextPage = "signup_ok.jsp";
			
			int resultForSignup = memberService.signupConfirm(request, response); // 0 or 1이상
			
			if (resultForSignup <= 0) {
				
				nextPage = "signup_ng.jsp";
				
			}
			
			break;
			
			
		case "/signin_form.mem": // 로그인 양식
			
			nextPage = "signin_form.jsp";
			
			break;
		
			
		case "/signin_confirm.mem": // 로그인 확인
			
			nextPage = "index.jsp"; // 로그인 화면으로 다시 돌아가기
			
			boolean resultForSignIn = memberService.loginConfirm(request, response);
			
			if (!resultForSignIn) {
				
				nextPage = "signin_form.jsp";
				
			}
			
			break;
			
			
		case "/update_form.mem": // 수정 양식
		
			nextPage = "/update_form.jsp";
			
			break;
			
		case "/update_confirm.mem":
			
			nextPage = "update_ok.jsp";
			
			int resultForUpdate = memberService.updateConfirm(request, response);

		    if (resultForUpdate <= 0) {
		        nextPage = "update_ng.jsp";
		    }

		    break;
			
		}
		
		RequestDispatcher dispatcher =  request.getRequestDispatcher(nextPage);
		dispatcher.forward(request, response);
		
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		request.setCharacterEncoding("UTF-8");
		doGet(request, response);
		
	}

}

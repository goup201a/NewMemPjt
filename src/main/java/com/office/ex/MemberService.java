package com.office.ex;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class MemberService {
	
	MemberDao memberDao = new MemberDao();

	public int signupConfirm(HttpServletRequest request, HttpServletResponse response) {
		
		String memId = request.getParameter("memId");  
		String memPw = request.getParameter("memPw"); 
		String memMail = request.getParameter("memMail");  
		
		System.out.println("memId: " + memId);
		System.out.println("memPw: " + memPw);
		System.out.println("memMail: " + memMail);
		
		int result = memberDao.insertNewMember(memId, memPw, memMail);
		
		if (result > 0) {
			
			System.out.println("SIGNUP SUCCESS!!");
			
		} else {
			
			System.out.println("SIGNUP FAIL!!");
			
		}
		
		return result;
		
	}

	public boolean loginConfirm(HttpServletRequest request, HttpServletResponse response) {
		
		String memId = request.getParameter("memId");  // chloe
		String memPw = request.getParameter("memPw");  // 1234
		
		boolean result = memberDao.selectMemberByIdAndPw(memId, memPw);
		
		if (result) {
			
		    System.out.println("SIGNIN SUCCESS!!");
		    
		} else {
			
		    System.out.println("SIGNIN FAIL!!");
		    
		}
		
		return result;
		
	}

	public int updateConfirm(HttpServletRequest request, HttpServletResponse response) {
		
		String memId = request.getParameter("memId");
	    String memMail = request.getParameter("memMail");

	    int result = memberDao.updateMemberMail(memId, memMail);

	    return result;
		
	}
	
	
	
}
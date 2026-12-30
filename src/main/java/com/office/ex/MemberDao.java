package com.office.ex;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class MemberDao {
	
	final private String DRIVER = "com.mysql.cj.jdbc.Driver";
	final private String URL = "jdbc:mysql://192.168.56.101:3306/db_member";
	final private String USERNAME = "root";
	final private String PASSWORD = "1234";

	// CREATE
	public int insertNewMember(String memId, String memPw, String memMail) {
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		int result = 0;
		
		try {
			
			// 1. 드라이버 로딩 in 메모리
			Class.forName(DRIVER);
			
			// 2. Connection
			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD); // 지금 객체 생성 누락 됨.. conn으로 안받아줘서 그럼
			
			// 3. Query문 작업지시서
			String sql = "insert into tbl_member(memId, memPw, memMail) "
					+ "values(?, ?, ?)"; // syntex 에러.. 
			
			// 4. 일꾼 생성
			pstmt = conn.prepareStatement(sql);
			
			// 5. 일꾼에게 데이터 주입
			pstmt.setString(1, memId);
			pstmt.setString(2, memPw);
			pstmt.setString(3, memMail);
			
			// 6. 일꾼에게 업무 지시
			result = pstmt.executeUpdate();
			
			
		} catch (Exception e) {
			
			e.printStackTrace();
			
		} finally {
			
			try {
				
				// 외부 자원 해제
				if (pstmt != null) pstmt.close();
				if (conn != null) conn.close();
				
			} catch (Exception e2) {
				
				e2.printStackTrace();
				
			}
			
		}
		
		return result;
		
	}

	
	// READ
	public boolean selectMemberByIdAndPw(String memId, String memPw) {

	    Connection conn = null;
	    PreparedStatement pstmt = null;
	    ResultSet rs = null;

	    boolean result = false;

	    try {

	        Class.forName(DRIVER);
	        
	        conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);

	        String sql = "SELECT memId, memMail FROM tbl_member "
	                   + "WHERE memId = ? AND memPw = ?";

	        pstmt = conn.prepareStatement(sql);

	        pstmt.setString(1, memId);
	        pstmt.setString(2, memPw);

	        rs = pstmt.executeQuery();

	        if (rs.next()) {
	            result = true;
	        }

	    } catch (Exception e) {
	        e.printStackTrace();

	    } finally {
	    	
	        try {
	            // 외부 자원 해제
	            if (rs != null) rs.close();
	            if (pstmt != null) pstmt.close();
	            if (conn != null) conn.close();

	        } catch (Exception e2) {
	        	
	            e2.printStackTrace();
	            
	        }
	    }

	    return result;
	    
	}

	// UPDATE
	public int updateMemberMail(String memId, String memMail) {
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		int result = 0;
		
		try {
			
			// 1. 드라이버 로딩 in 메모리
			Class.forName(DRIVER);
			
			// 2. Connection
			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD); // 지금 객체 생성 누락 됨.. conn으로 안받아줘서 그럼
			
			// 3. Query문 작업지시서
			String sql = "UPDATE tbl_member SET memMail = ?"
					+ " WHERE memId = ?";
			
			// 4. 일꾼 생성
			pstmt = conn.prepareStatement(sql);
			
			// 5. 일꾼에게 데이터 주입
			pstmt.setString(1, memMail);
			pstmt.setString(2, memId); // 1이 아니라 2인 상태였음
			
			// 6. 일꾼에게 업무 지시
			result = pstmt.executeUpdate();
			
			
		} catch (Exception e) {
			
			e.printStackTrace();
			
		} finally {
			
			try {
				
				// 외부 자원 해제
				if (pstmt != null) pstmt.close();
				if (conn != null) conn.close();
				
			} catch (Exception e2) {
				
				e2.printStackTrace();
				
			}
			
		}
		
		return result;
		
	}
		
		
		
		
	}

package edu.kh.jdbc.comon;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Properties;

public class JDBCTemplate {
	
	
	//필드
		private static Connection conn = null;
		
		
		
		//메서드
		/**
		 * 
		 * 
		 * 호출시 Dennection 객체를 생성하여 호줄한곡으로 
		 * 반환하ㅡ는 메서드 
		 * 
		 */
		public static Connection getConnection() {
			
			try {
				// 이전에 참조하던 Connection 객체가 존재하고
				// 아직 close() 된 상태가 아니라면
				// 새로 만들지 않고 기존 Connection 반환
				
				
				if(conn != null && !conn.isClosed())return conn;
				
				Properties prop = new Properties();
				
				prop.loadFromXML(new FileInputStream("driver.xml"));
				
				Class.forName(prop.getProperty("driver"));
				
				conn = DriverManager.getConnection(prop.getProperty("url"),
												   prop.getProperty("userName"),
												   prop.getProperty("password"));
				
				conn.setAutoCommit(false);
				
				
			} catch (Exception e) {
				System.out.println("커낵션 생성중 예외 발생");
				e.printStackTrace();
			}
			
			return conn;
			
		}
		
		/**
		 *전달 받은 커넥션에서 수행한 SQL을 Commit 하는 메서드
		 */
		public static void commit(Connection coon) {
			try {
				if(conn != null && !conn.isClosed())conn.commit();
				
			} catch (Exception e) {
				System.out.println("커밋 중 예외 발생");
				e.printStackTrace();
			}
			
			
		}
		/**전달 받은 커넥션에서 수행한 SQL을 ROLLBACK 하는 메서드
		 * @param conn
		 */
		public static void rollback(Connection conn) {
			
			try {
				if(conn != null && !conn.isClosed()) conn.rollback();
				
			} catch (Exception e) {
				System.out.println("롤백 중 예외발생");
				e.printStackTrace();
			}
			
		}
		/** 전달받은 커넥션을 close(자원반환) 하는 메서드
		 * @param conn
		 */
		public static void close(Connection conn) {
			
			try {
				if(conn != null && !conn.isClosed()) conn.close();
				
			} catch (Exception e) {
				System.out.println("커넥션 close() 중 예외발생");
				e.printStackTrace();
			}
			
		}
		
		/** 전달 받은 Statement or PreparedStatement 둘 다 close()하는 메서드
		 * + 다형성의 업캐스팅 적용
		 * -> PreparedStatement는 Statement 의 자식
		 * @param stmt
		 */
		public static void close(Statement stmt) {
			
			try {
				if(stmt != null && !stmt.isClosed()) stmt.close();
				
			} catch (Exception e) {
				System.out.println("Statement close()중 예외 발생");
				e.printStackTrace();
			}
			
		}
		/** 전달 받은 ResultSet을 close() 하는 메서드
		 * @param rs
		 */
		public static void close(ResultSet rs) {
			
			try {
				if(rs != null && !rs.isClosed()) rs.close();
				
			} catch (Exception e) {
				System.out.println("ResultSet close() 중 예외 발생");
				e.printStackTrace();
			}
			
		}

}

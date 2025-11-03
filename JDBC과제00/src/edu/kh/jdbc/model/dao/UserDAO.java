 package edu.kh.jdbc.model.dao;

 import static edu.kh.jdbc.comon.JDBCTemplate.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import edu.kh.jdbc.model.dto.User;

//import static : 지정된 경로에 존재하는 static 구문을 모두 얻어와
//클래스명.메서드명() 이 아닌 메서드명() 만 작성해도 호출 가능하게 함.
public class UserDAO {
	
	private Statement stmt = null;
	private PreparedStatement pstmt = null;
	private ResultSet rs = null;
	
	
	/**1.
	 * @param conn
	 * @param user
	 * @return
	 * @throws Exception 
	 */
	public int insertUser(Connection conn, User user) throws Exception {
		 
		int result = 0;
		
		try {
			
			String sql = """
					INSERT INTO KH_STUDENT
					VALUES(SEQ_STD_NO.NEXTVAL, ?, ?, ?, DEFAULT) 
					""";
			
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setString(1, user.getStdName());
			pstmt.setString(2, user.getStdAge());
			pstmt.setString(3, user.getMajor());
			
			result = pstmt.executeUpdate();
			
		} finally {
			close(pstmt);
		}
		
		
		return result;
	}


	public List<User> selectAll(Connection conn) throws Exception {
		
		
		List<User> userList = new ArrayList<User>();

		try {
		
			String sql = """
					SELECT STD_NO, STD_NAME, STD_AGE, MAJOR,
					TO_CHAR(ENT_DATE, 'YYYY"년" MM"월" DD"일"') ENT_DATE
					FROM KH_STUDENT
					ORDER BY STD_NO
					""";

			pstmt = conn.prepareStatement(sql);

			rs = pstmt.executeQuery();
			
			while (rs.next()) {

				int stdNo = rs.getInt("STD_NO");
				String stdName = rs.getString("STD_NAME");
				String stdAge = rs.getString("STD_AGE");
				String major = rs.getString("MAJOR");
				String entDate = rs.getString("ENT_DATE");

				User user = new User(stdNo,stdName,stdAge,major,entDate);

				userList.add(user);

			}

		} finally {

			close(rs);
			close(pstmt);

		}

		return userList;
	}


	/**3-1
	 * @param conn
	 * @param user
	 * @param stdNo
	 * @return
	 * @throws Exception 
	 */
	public int findStd(Connection conn, String stdNo) throws Exception {
		
		int result = 0;
		
		try {
			
			String sql = """
					SELECT STD_NO
					FROM KH_STUDENT
					WHERE STD_NO = ?
					""";
			
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setString(1, stdNo);
			
			rs = pstmt.executeQuery();
			
			if(rs.next()) {
				
				
			}
			
		} finally {
			
		}
		
		return result;
	}
	
	
}

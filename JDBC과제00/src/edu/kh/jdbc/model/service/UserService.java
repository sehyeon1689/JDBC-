package edu.kh.jdbc.model.service;

import java.sql.Connection;
import java.util.List;

import static edu.kh.jdbc.comon.JDBCTemplate.*;
import edu.kh.jdbc.comon.JDBCTemplate;
import edu.kh.jdbc.model.dao.UserDAO;
import edu.kh.jdbc.model.dto.User;

//(Model 중 하나)Service : 비즈니스 로직을 처리하는 계층,
//데이터를 가공하고 트랜잭션(commit, rollback) 관리 수행
public class UserService {

	private UserDAO dao = new UserDAO();
	public Connection conn = null;

	
	
	/**1.
	 * @param user
	 * @return
	 * @throws Exception 
	 */
	public int insertStd(User user) throws Exception {

		conn = JDBCTemplate.getConnection();

		int result = dao.insertUser(conn, user);

		// 4. DML(INSERT) 수행 결과에 따라 트랜잭션 제어 처리
		if (result > 0) { // INSERT 성공
			commit(conn);

		} else { // INSERT 실패
			rollback(conn);
		}
		
		close(conn);

		return result;
	}



	/**2.
	 * @return
	 * @throws Exception 
	 */
	public List<User> selectAll() throws Exception {
		
		conn = JDBCTemplate.getConnection();

		List<User> userList = dao.selectAll(conn);
		
		close(conn);
		
		return userList;
		
	}



	public int findStd(String stdNo) throws Exception {
		
		conn = JDBCTemplate.getConnection();
		
		int result = dao.findStd(conn, stdNo);
		
		close(conn);
		
		return result;
	}

}

package dao.du;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import dto.du.EmpDeptDTO;

public class EmpDeptDAO {
	private Connection getConnection() throws ClassNotFoundException, SQLException { //DBMS접속
		Class.forName("com.mysql.cj.jdbc.Driver");
	    Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3305/spring5fs", "root", "1234");
		return conn;
	}
	
	public List<EmpDeptDTO> selectList(){
		List<EmpDeptDTO> list = new ArrayList<EmpDeptDTO>();
		EmpDeptDTO dto = null;
		PreparedStatement  stmt = null;
		Connection conn = null;
		ResultSet rs = null;
		try {
			conn = getConnection();
			stmt = conn.prepareStatement("select * from emp e, dept d where e.DEPTNO = d.DEPTNO");
			rs = stmt.executeQuery();
			
			while(rs.next()) {
				int empno = rs.getInt("empno");
				String ename = rs.getString("ename");
				int sal = rs.getInt("sal");
				int deptno = rs.getInt("deptno");
				String dname = rs.getString("dname");
				String loc = rs.getString("loc");
				dto = new EmpDeptDTO(empno, ename, sal, deptno, dname, loc);
				list.add(dto);
			}
		} catch (SQLException e) {
			System.out.println("데이터베이스 오류: " + e.getMessage());
		} catch (ClassNotFoundException e) {
			System.out.println("드라이버를 찾을 수 없습니다: " + e.getMessage());
		} finally {
			try {
				if(rs != null) rs.close();
				if(conn != null) conn.close();
				if(stmt != null) stmt.close();
			} catch (SQLException e) {
				System.out.println("리소스를 닫는 중 오류 발생: " + e.getMessage());
			}
		}
		return list;
	}
}

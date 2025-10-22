package com.codegnan.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DeleteRecordWithoutInput {
	static final String jdbc_Url="jdbc:mysql://localhost:3306/jfs32";
    static final String userName="root";
    static final String password="root";
    
	public static void main(String[] args) {
		try(Connection con=DriverManager.getConnection(jdbc_Url,userName,password);
				Statement st=con.createStatement()){
			String query="DELETE FROM EMPLOYEE WHERE ENO=111";
			int res=st.executeUpdate(query);
			System.out.println(res+ "rows deleted");
		}catch(SQLException e) {
			e.printStackTrace();
		}
		

	}

}

package com.codegnan.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class UpdateSingleRecordWithOutInput {
	static final String jdbc_Url="jdbc:mysql://localhost:3306/jfs32";
    static final String userName="root";
    static final String password="root";
    
    static void display() {
    	try(Connection con=DriverManager.getConnection(jdbc_Url,userName,password);
    			Statement st=con.createStatement()){
    		  String query="SELECT * FROM EMPLOYEE";
    		  ResultSet res=st.executeQuery(query);
    		  System.out.println("ENO\tENAME\tESAL\tEADDR");
    		  System.out.println("=======================================================");
    		  while(res.next()) {
    			  int eno=res.getInt(1);
    			  String ename=res.getString(2);
    			  double esal=res.getDouble(3);
    			  String eaddr=res.getString(4);
    			  System.out.println(eno+"\t" + ename + "\t" + esal+ "\t" +eaddr);
    		   }
    			  
    		  }catch(SQLException e) {
    			  e.printStackTrace();
    		  }
    	}
	public static void main(String[] args) {
		display();
		try(Connection con=DriverManager.getConnection(jdbc_Url,userName,password);
				Statement st=con.createStatement()){
			String query="UPDATE EMPLOYEE SET ENAME='POOJA',ESAL=60000 WHERE ENO=222";
			int res=st.executeUpdate(query);
			System.out.println(res+ "rows deleted");
		}catch(SQLException e) {
			e.printStackTrace();
		}
		display();
	}

}

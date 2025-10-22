package com.codegnan.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class DeleteMultipleRecordsWithUserInput {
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
		Scanner sc=new Scanner(System.in);
	
		try(Connection con=DriverManager.getConnection(jdbc_Url,userName,password);
				Statement st=con.createStatement()){
			System.out.println("Enter no of records to delete");
			int n=sc.nextInt();
			
			for(int i=0;i<n;i++) {
				System.out.println("Enter the id to delete");
				int id=sc.nextInt();
			String sql="DELETE FROM EMPLOYEE WHERE ENO=" + id;
			int res=st.executeUpdate(sql);
			System.out.println(res + "rows deleted");
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		display();
		
	}

}

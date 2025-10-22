package com.codegnan.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class InsertTableRecords {
	static final String jdbc_Url="jdbc:mysql://localhost:3306/jfs32";
    static final String userName="root";
    static final String password="root";
	public static void main(String[] args) {
		try(Connection connection=DriverManager.getConnection(jdbc_Url,userName,password);
		Statement statement=connection.createStatement()){

	    Scanner sc1=new Scanner(System.in);
	    System.out.println("enter number of records to insert");
	    int no=sc1.nextInt();
	    for(int i=0;i<no;i++) {
	    System.out.println("enter details for record:"+(i+1));
	    	
	    System.out.println("Enter employee number:");
	    int eno=sc1.nextInt();
	    System.out.println("enter employee name:");
	    String ename=sc1.next();
	    System.out.println("enter employee salary:");
	    double esal=sc1.nextDouble();
	    System.out.println("enter employee address:");
	    String eaddr=sc1.next();
	    
        String insertsql="insert into employee(eno,ename,esal,eaddr)"
        		+ " values("+eno+",'"+ename+"',"+esal+",'"+eaddr+"')";  
        int rowsAffected=statement.executeUpdate(insertsql);
        if(rowsAffected==1) {
        	System.out.println("Record" +(i+1)+ "inseted successfully");
        }else {
        	System.out.println("Failed to insert record");
        }
	  }
	}catch(SQLException e) {
		e.printStackTrace();
	}
  }
}

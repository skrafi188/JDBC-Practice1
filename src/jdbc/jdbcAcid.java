package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.*;
import java.sql.SQLException;
import java.util.Scanner;

public class jdbcAcid{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url="jdbc:mysql://localhost:3306/palle";
		String un="root";
		String pass="Rafi@4012";
		String a="insert into jdbc values(?,?);";
		Connection con=null;
		PreparedStatement  pstmt=null;
		
		
       try{
    	   Class.forName("com.mysql.cj.jdbc.Driver");
    	   System.out.println("Drive Loaded successfully");
    	   con=DriverManager.getConnection(url,un,pass);
    	   System.out.println("connection established");
    	   pstmt=con.prepareStatement(a);
    	   Scanner sc=new Scanner(System.in);
    	   System.out.println("Enter the number of rows to be inserted:");
    	   int n=sc.nextInt();
    	   
    	   con.setAutoCommit(false);
    	   
    	   for(int i=1;i<=n;i++) {
    	   System.out.println("Enter Id:");
    	   int id=sc.nextInt();
    	   System.out.println("Enter Name");
    	   String name=sc.next();
    	   pstmt.setInt(1, id);
    	   pstmt.setString(2, name);
    	   pstmt.execute();
    	  
    	   }
    	   
    	   con.commit();
    	   System.out.println("Success");
    	   sc.close();
    	   	   
       }
       catch(ClassNotFoundException e) {
    	   e.printStackTrace();
       }
       catch(SQLException e) {
    	   System.out.println("Connection failed");
    	   
       }
       try {
       pstmt.close();
	   con.close();
       }
       catch(SQLException e) {
    	   System.out.println("Connection failed");
       }

	}

}

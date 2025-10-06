package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class jdbcPreparedStatement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url="jdbc:mysql://localhost:3306/palle";
		String un="root";
		String pass="Rafi@4012";
		String a="insert into jdbc values(?,?);";
		String b="select * from jdbc;";
		Connection con=null;
		PreparedStatement  pstmt=null;
		Statement stmt=null;
		ResultSet res=null;
		
		
       try{
    	   Class.forName("com.mysql.cj.jdbc.Driver");
    	   System.out.println("Drive Loaded successfully");
    	   con=DriverManager.getConnection(url,un,pass);
    	   System.out.println("connection established");
    	   stmt=con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE,0);
    	   pstmt=con.prepareStatement(a);
    	   Scanner sc=new Scanner(System.in);
    	   System.out.println("Enter Id:");
    	   int id=sc.nextInt();
    	   System.out.println("Enter Name");
    	   String name=sc.next();
    	   sc.close();
    	   pstmt.setInt(1, id);
    	   pstmt.setString(2, name);
    	   pstmt.execute();
    	   res=stmt.executeQuery(b);
    	   
    	   
    	   while(res.next()) {
    		   System.out.println(res.getInt(1)+" "+res.getString(2));
    	   }
    	   
    	   
       }
       catch(ClassNotFoundException e) {
    	   e.printStackTrace();
       }
       catch(SQLException e) {
    	   System.out.println("Connection failed");
    	   
       }
       try {
       pstmt.close();
	   stmt.close();
	   con.close();
	   res.close();
       }
       catch(SQLException e) {
    	   System.out.println("Connection failed");
       }

	}

}

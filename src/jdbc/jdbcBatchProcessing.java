package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class jdbcBatchProcessing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// TODO Auto-generated method stub
				String url="jdbc:mysql://localhost:3306/palle";
				String un="root";
				String pass="Rafi@4012";
				String a1="insert into jdbc values(11,'ok')";
				String a2="insert into jdbc values(12,'ok')";
				String a3="insert into jdbc values(13,'ok')";
				
				String b="select * from jdbc;";
				Connection con=null;
				Statement  stmt=null;
				ResultSet res=null;
				
				
				
		       try{
		    	   Class.forName("com.mysql.cj.jdbc.Driver");
		    	   System.out.println("Drive Loaded successfully");
		    	   con=DriverManager.getConnection(url,un,pass);
		    	   System.out.println("connection established");
		    	   stmt=con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE,0);
		    	   stmt.addBatch(a1);
		    	   stmt.addBatch(a2);
		    	   stmt.addBatch(a3);
		    	   
		    	   //By Batch Processing we can reduce the number of interaction with Hard Disk
		    	   //we can Execute a large number of queries using BatchProcessing
		    	   
		  
		    	   stmt.executeBatch();
		    	   System.out.println("Queries Executed Successfully");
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
			   stmt.close();
			   con.close();
			   res.close();
		       }
		       catch(SQLException e) {
		    	   System.out.println("Connection failed");
		       }
		}

}


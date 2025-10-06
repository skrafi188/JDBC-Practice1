package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class jdbcInsert {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url="jdbc:mysql://localhost:3306/palle";
		String un="root";
		String pass="Rafi@4012";
		String a="insert into jdbc values(7,'ok')";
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
    	   stmt.execute(a);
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

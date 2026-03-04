package saishruthi.com.myfirst;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) throws ClassNotFoundException
    {
        String url="jdbc:mysql://localhost:3306/myfirst";  
        String un="root";
        String pwd="8559";

        Class.forName("com.mysql.cj.jdbc.Driver");
        try {
      Connection con= DriverManager.getConnection(url, un,pwd);
      Statement s=con.createStatement();
      //int r=s.executeUpdate("insert into emp(id,name,address)VALUES('103','Sai','hyd')");
      //int r=s.executeUpdate("update emp SET address='knr' where id='103'");
      ResultSet rs=s.executeQuery("select *from emp");
      while(rs.next()) {
    	  System.out.println(rs.getInt("id")+"" +rs.getNString("name")+""+rs.getNString("address"));
      }
      System.out.println("record inserted successfully");
        }catch(SQLException e) {
        	e.printStackTrace();
        	
        }
            //System.out.println("Connection Successfull");
        
      }
}
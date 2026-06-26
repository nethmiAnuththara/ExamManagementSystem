/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Project;
import java.sql.*;

/**
 *
 * @author Lenovo
 */
public class ConnectionProvider {
    public static Connection getCon()
    {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
             
           Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3308/qems","root","P20021015nethmi!@#");
           return con;
        }
        
        catch(Exception e)
        {
         
            return null;
        }
    }
    /**
     *
     * @param args
     */
    public static void main(String[] args) {
        Connection con = getCon();
        if(con != null) {
            System.out.println("Connection successful!");
        } else {
            System.out.println("Connection failed!");
        }
    }
}
    
    


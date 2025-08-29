package applicationtrail2;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author mahir
 */
import java.sql.*;
import java.util.*;

class DataBase{

public class Connection
   {
        static Connection con;
        public static Connection getConnection()
            {
                try 
                {
                    Class.forName("com.mysql.cj.jdbc.Driver");
                    con = (Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/placement_management1","root","student");
                } 
                catch (Exception ex) 
                {
                    //Logger.getLogger(ApplicationTRAIL2.class.getName()).log(Level.SEVERE, null, ex);
                }
                return con;
            }
 }
}
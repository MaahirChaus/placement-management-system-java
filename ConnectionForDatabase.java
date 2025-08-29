/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package applicationtrail2;

/**
 *
 * @author mahir
 */

import java.sql.*;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ConnectionForDatabase {
    public Connection conn;

      

    private void connectToDatabase() {
        String url = "jdbc:mysql://localhost:3306/placement_management1"; // Change as needed
        String user = "root";
        String password = "student";

        try {
             Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url, user, password);
            System.out.println("Connection successful!");
        } catch (SQLException e) {
            System.out.println("Connection failed: " + e.getMessage());
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(ConnectionForDatabase.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    private void loadData() {
    String query = "SELECT * FROM yourTable"; // Change as needed
    try {
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(query);
        // Process ResultSet and update your GUI (e.g., JTable)
        /*while (rs.next()) {
            // Retrieve data and update components
        }*/
    } catch (SQLException e) {
        System.out.println("Error loading data: " + e.getMessage());
    }
}

    public Statement createStatement() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    /*public ConnectionForDatabase getConnection() {
        return conn;
    }*/
 
    
}

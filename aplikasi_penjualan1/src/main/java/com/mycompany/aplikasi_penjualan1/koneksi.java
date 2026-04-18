/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aplikasi_penjualan1;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author Ray Erlangga
 */
public class koneksi {
    private static Connection mysqlconfig;
    
    public static Connection configDB() throws SQLException {
        try {
            
            String url = "jdbc:mysql://localhost:3306/penjualan"; 
            String user = "root"; 
            String pass = "";     
            // Registrasi Driver
            DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
            
            // Membuat koneksi
            mysqlconfig = DriverManager.getConnection(url, user, pass);            
            
        } catch (SQLException e) {
            System.err.println("Koneksi gagal: " + e.getMessage()); 
        }
        return mysqlconfig;
    }
}

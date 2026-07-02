package uas_pem2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConfig {
    private static Connection conn;
    public static Connection configDB() throws SQLException {
        try {
            if (conn == null || conn.isClosed()) {
                String url = "jdbc:mysql://localhost:3306/uas_pem2";
                String user = "root";
                String pass = ""; // Isi jika mysql kamu menggunakan password
                DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
                conn = DriverManager.getConnection(url, user, pass);
            }
        } catch (Exception e) {
            System.err.println("Koneksi Database Gagal: " + e.getMessage());
        }
        return conn;
    }
}
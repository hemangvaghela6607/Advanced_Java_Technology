package com.tuitionfee.util;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Reusable JDBC Connection Utility for PostgreSQL (Supabase).
 * Demonstrates standard JDBC DriverManager connection handling,
 * reading configuration from environment variables or db.properties.
 */
public class DBConnection {

    private static String url = "jdbc:postgresql://aws-0-ap-south-1.pooler.supabase.com:5432/postgres?sslmode=require";
    private static String username = "tuition_app.aekthcuqzsncubparwmv";
    private static String password = "";
    private static String driver = "org.postgresql.Driver";

    static {
        try {
            // Load configuration from db.properties if available
            InputStream in = DBConnection.class.getClassLoader().getResourceAsStream("db.properties");
            if (in != null) {
                Properties props = new Properties();
                props.load(in);
                url = props.getProperty("db.url", url);
                username = props.getProperty("db.username", username);
                password = props.getProperty("db.password", password);
                driver = props.getProperty("db.driver", driver);
            }

            // Override with cloud environment variables if provided
            String envUrl = System.getenv("DB_URL");
            if (envUrl != null && !envUrl.trim().isEmpty()) {
                url = envUrl.trim();
            }
            String envUser = System.getenv("DB_USERNAME");
            if (envUser != null && !envUser.trim().isEmpty()) {
                username = envUser.trim();
            }
            String envPass = System.getenv("DB_PASSWORD");
            if (envPass != null && !envPass.trim().isEmpty()) {
                password = envPass.trim();
            }
            String envDriver = System.getenv("DB_DRIVER");
            if (envDriver != null && !envDriver.trim().isEmpty()) {
                driver = envDriver.trim();
            }

            // Register PostgreSQL JDBC Driver class
            Class.forName(driver);
        } catch (Exception e) {
            System.err.println("[DBConnection] Error loading database driver or properties: " + e.getMessage());
        }
    }

    /**
     * Obtains a new JDBC Connection to MySQL.
     * @return Connection object
     * @throws SQLException if a database access error occurs
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }

    /**
     * Safely closes a JDBC connection.
     * @param connection the Connection to close
     */
    public static void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                System.err.println("[DBConnection] Failed to close connection: " + e.getMessage());
            }
        }
    }
}

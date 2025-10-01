package database;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectDatabase {
    private static final String url = "jdbc:mysql://localhost:3306/tsubasa_session17?createDatabaseIfNotExist=true&useSSL=false";
    private static final String user = "root";
    private static final String password = "12345678";

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            System.out.println("Kết nối cơ sở dũ liệu thất bại");
            System.out.println(e.getMessage());
            return null;
        }
    }
}

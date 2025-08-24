package app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DB {
    // Set your credentials before running
    private static final String URL  =
            "jdbc:sqlserver://localhost:1433;databaseName=StudentInformation;encrypt=true;trustServerCertificate=true;";
    private static final String USER = "sa";           // or your SQL login
    private static final String PASS = "1234";    // <-- put your password

    public static Connection getConnection() throws SQLException {
        try { Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver"); } catch (ClassNotFoundException ignored) {}
        return DriverManager.getConnection(URL, USER, PASS);
    }
}

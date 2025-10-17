import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConfig {
    static final String URL = "jdbc:mysql://bytexldb.com:5051/db_43zvtt6dj";
    static final String USER = "user_43zvtt6dj";
    static final String PASSWORD = "p43zvtt6dj";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}

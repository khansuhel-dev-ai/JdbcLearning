import java.sql.*;

/**
 * DBUtil - Standard JDBC Utility class.
 * 
 * Responsibilities:
 * 1. Loads and registers the JDBC driver once (using static block).
 * 2. Centralizes database configuration (URL, username, password).
 * 3. Provides connection factory method getConnection().
 * 4. Provides safe resource-closing methods.
 * 5. Provides common reusable operations (e.g. executeUpdate with dynamic parameters).
 */
public class DBUtil {

    // 1. Database Configuration Constants (Supports Environment Variables with Defaults)
    private static final String URL = System.getenv().getOrDefault("DB_URL", "jdbc:mysql://localhost:3306/stock_management");
    private static final String USERNAME = System.getenv().getOrDefault("DB_USER", "root");
    private static final String PASSWORD = System.getenv().getOrDefault("DB_PASSWORD", "");
    private static final String DRIVER_CLASS = "com.mysql.cj.jdbc.Driver";

    // 2. Static block: Driver is loaded ONLY ONCE when the class is referenced
    static {
        try {
            Class.forName(DRIVER_CLASS);
        } catch (ClassNotFoundException e) {
            System.err.println("Failed to load MySQL JDBC Driver: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // 3. Private constructor: Utility classes should not be instantiated
    private DBUtil() {}

    /**
     * Common Operation: Establishes and returns a new database Connection.
     * 
     * @return active java.sql.Connection
     * @throws SQLException if a connection cannot be established
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }

    /**
     * Common Operation: Safely closes ResultSet, Statement, and Connection.
     * Handles null checks and catches SQLExceptions to keep code clean.
     */
    public static void close(Connection connection, Statement statement, ResultSet resultSet) {
        if (resultSet != null) {
            try {
                resultSet.close();
            } catch (SQLException e) {
                System.err.println("Error closing ResultSet: " + e.getMessage());
            }
        }
        if (statement != null) {
            try {
                statement.close();
            } catch (SQLException e) {
                System.err.println("Error closing Statement: " + e.getMessage());
            }
        }
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                System.err.println("Error closing Connection: " + e.getMessage());
            }
        }
    }

    /**
     * Overloaded close method when no ResultSet is involved (INSERT, UPDATE, DELETE).
     */
    public static void close(Connection connection, Statement statement) {
        close(connection, statement, null);
    }

    /**
     * Common Operation: Executes any DML query (INSERT, UPDATE, DELETE)
     * using variable arguments (varargs) with PreparedStatement.
     * Automatically handles opening connection, setting parameters, and closing.
     *
     * Example:
     *   DBUtil.executeUpdate("DELETE FROM products WHERE id = ?", 5);
     *
     * @param sql    The parameterized SQL string with '?' placeholders
     * @param params Values to substitute for '?' placeholders
     * @return number of rows affected
     */
    public static int executeUpdate(String sql, Object... params) throws SQLException {
        try (Connection connection = getConnection();
             PreparedStatement pstmt = connection.prepareStatement(sql)) {

            // Bind each parameter to its corresponding '?' placeholder (1-based index)
            for (int i = 0; i < params.length; i++) {
                pstmt.setObject(i + 1, params[i]);
            }

            return pstmt.executeUpdate();
        }
    }
}


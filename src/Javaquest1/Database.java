package Javaquest1;

import java.sql.*;

public class Database {

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(
                "jdbc:sqlite:javaquest_simple.db"
        );
    }

    public static void initialize() {

        String usersSql = "CREATE TABLE IF NOT EXISTS users ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "username TEXT NOT NULL UNIQUE,"
                + "email TEXT,"
                + "password TEXT NOT NULL"
                + ");";

        String scoresSql = "CREATE TABLE IF NOT EXISTS scores ("
                + "username TEXT PRIMARY KEY,"
                + "score TEXT"
                + ");";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) {

            stmt.execute(usersSql);
            stmt.execute(scoresSql);

            System.out.println("Database ready.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static boolean registerUser(
            String username, String email, String password)
            throws SQLException {

        String sql = "INSERT INTO users "
                + "(username, email, password) VALUES (?, ?, ?)";

        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, email);
            ps.setString(3, password);

            return ps.executeUpdate() > 0;
        }
    }

    public static boolean loginUser(
            String username, String password)
            throws SQLException {

        String sql = "SELECT * FROM users "
                + "WHERE username = ? AND password = ?";

        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public static void saveScore(String username, String score)
            throws SQLException {

        String sql = "INSERT OR REPLACE INTO scores "
                + "(username, score) VALUES (?, ?)";

        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, score);

            ps.executeUpdate();
        }
    }

    public static String getScore(String username)
            throws SQLException {

        String sql = "SELECT score FROM scores WHERE username = ?";

        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getString("score");
                }

                return "0";
            }
        }
    }
}
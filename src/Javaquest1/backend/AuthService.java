
package Javaquest1.backend;

import java.sql.SQLException;
import Javaquest1.Database;

public class AuthService {

    // User registration
    public boolean register(String username, String email, String password)
            throws SQLException {

        if (username == null || username.isBlank()
                || password == null || password.isEmpty()) {
            return false;
        }

        return Database.registerUser(
                username.trim(),
                email == null ? "" : email.trim(),
                password
        );
    }

    // User login
    public boolean login(String username, String password)
            throws SQLException {

        if (username == null || username.isBlank()
                || password == null || password.isEmpty()) {
            return false;
        }

        return Database.loginUser(
                username.trim(),
                password
        );
    }
}

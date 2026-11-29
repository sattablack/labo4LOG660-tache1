
package ca.ets.log660.webflix;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Arrays;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;

public final class DatabaseConnection {

    private static final String URL =
            "jdbc:oracle:thin:@//bdlog660.ens.ad.etsmtl.ca:1521/ORCLPDB1";

    private static final String USER = "EQUIPE108";

    private DatabaseConnection() {
    }

    public static Connection getConnection() throws SQLException {

        JPasswordField passwordField = new JPasswordField(20);

        int choix = JOptionPane.showConfirmDialog(
                null,
                passwordField,
                "Mot de passe Oracle - EQUIPE108",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (choix != JOptionPane.OK_OPTION) {
            throw new IllegalStateException("Connexion annulee.");
        }

        char[] secret = passwordField.getPassword();

        try {
            return DriverManager.getConnection(
                    URL,
                    USER,
                    new String(secret)
            );
        } finally {
            Arrays.fill(secret, '\0');
        }
    }
}

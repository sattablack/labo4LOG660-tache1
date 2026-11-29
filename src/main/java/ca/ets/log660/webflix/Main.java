
package ca.ets.log660.webflix;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try (
                Connection connection = DatabaseConnection.getConnection();
                Scanner scanner = new Scanner(System.in)
        ) {
            System.out.println("Connexion Oracle reussie !");

            LocationAnalyticsDAO dao =
                    new LocationAnalyticsDAO(connection);

            ConsoleMenu menu = new ConsoleMenu(dao, scanner);
            menu.demarrer();

        } catch (SQLException | IllegalStateException e) {
            System.err.println("Erreur : " + e.getMessage());
        }
    }
}

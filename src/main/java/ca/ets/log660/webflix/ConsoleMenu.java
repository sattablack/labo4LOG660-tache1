
package ca.ets.log660.webflix;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class ConsoleMenu {

    private final LocationAnalyticsDAO dao;
    private final Scanner scanner;

    public ConsoleMenu(LocationAnalyticsDAO dao, Scanner scanner) {
        this.dao = dao;
        this.scanner = scanner;
    }

    private String choisir(String titre, List<String> valeurs) {

        while (true) {
            System.out.println("\n--- " + titre + " ---");
            System.out.println("0. Tous");

            for (int i = 0; i < valeurs.size(); i++) {
                System.out.println((i + 1) + ". " + valeurs.get(i));
            }

            System.out.print("Votre choix : ");
            String saisie = scanner.nextLine().trim();

            try {
                int choix = Integer.parseInt(saisie);

                if (choix == 0) {
                    return "Tous";
                }

                if (choix >= 1 && choix <= valeurs.size()) {
                    return valeurs.get(choix - 1);
                }

            } catch (NumberFormatException e) {
                // Valeur non numerique : nouvelle saisie
            }

            System.out.println("Choix invalide. Reessayez.");
        }
    }

    public void demarrer() throws SQLException {

        List<String> groupesAge = dao.getGroupesAge();
        List<String> provinces = dao.getProvinces();
        List<String> jours = dao.getJours();
        List<String> mois = dao.getMois();

        boolean continuer = true;

        while (continuer) {

            System.out.println("\n============================");
            System.out.println("WEBFLIX - ANALYSE DES LOCATIONS");
            System.out.println("============================");

            String age = choisir("Groupe d'age", groupesAge);
            String province = choisir("Province", provinces);
            String jour = choisir("Jour de semaine", jours);
            String moisChoisi = choisir("Mois", mois);

            long resultat = dao.compterLocations(
                    age, province, jour, moisChoisi
            );

            System.out.println("\n========== RESULTAT ==========");
            System.out.println("Groupe d'age : " + age);
            System.out.println("Province     : " + province);
            System.out.println("Jour         : " + jour);
            System.out.println("Mois         : " + moisChoisi);
            System.out.println("------------------------------");
            System.out.println("Nombre de locations : " + resultat);
            System.out.println("==============================");

            System.out.print("\nNouvelle analyse ? (o/n) : ");
            continuer = scanner.nextLine().trim().equalsIgnoreCase("o");
        }

        System.out.println("Fin de l'application.");
    }
}

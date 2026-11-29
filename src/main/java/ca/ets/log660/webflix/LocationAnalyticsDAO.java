
package ca.ets.log660.webflix;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LocationAnalyticsDAO {

    private final Connection connection;

    public LocationAnalyticsDAO(Connection connection) {
        this.connection = connection;
    }

    // Lecture des valeurs possibles pour les menus
    private List<String> lireValeurs(String sql) throws SQLException {

        List<String> valeurs = new ArrayList<>();

        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                valeurs.add(rs.getString(1));
            }
        }

        return valeurs;
    }

    public List<String> getGroupesAge() throws SQLException {
        return lireValeurs("""
            SELECT groupeAge
            FROM DIM_CLIENT
            GROUP BY groupeAge
            ORDER BY TO_NUMBER(
                SUBSTR(groupeAge, 1, INSTR(groupeAge, '-') - 1)
            )
            """);
    }

    public List<String> getProvinces() throws SQLException {
        return lireValeurs("""
            SELECT DISTINCT province
            FROM DIM_CLIENT
            ORDER BY province
            """);
    }

    public List<String> getJours() throws SQLException {
        return lireValeurs("""
            SELECT jourSemaine
            FROM DIM_TEMPS
            GROUP BY jourSemaine
            ORDER BY CASE jourSemaine
                WHEN 'Monday' THEN 1
                WHEN 'Tuesday' THEN 2
                WHEN 'Wednesday' THEN 3
                WHEN 'Thursday' THEN 4
                WHEN 'Friday' THEN 5
                WHEN 'Saturday' THEN 6
                WHEN 'Sunday' THEN 7
            END
            """);
    }

    public List<String> getMois() throws SQLException {
        return lireValeurs("""
            SELECT moisAnnee
            FROM DIM_TEMPS
            GROUP BY moisAnnee
            ORDER BY CASE moisAnnee
                WHEN 'January' THEN 1
                WHEN 'February' THEN 2
                WHEN 'March' THEN 3
                WHEN 'April' THEN 4
                WHEN 'May' THEN 5
                WHEN 'June' THEN 6
                WHEN 'July' THEN 7
                WHEN 'August' THEN 8
                WHEN 'September' THEN 9
                WHEN 'October' THEN 10
                WHEN 'November' THEN 11
                WHEN 'December' THEN 12
            END
            """);
    }

    // Requête analytique avec les quatre filtres
    public long compterLocations(
            String groupeAge,
            String province,
            String jour,
            String mois
    ) throws SQLException {

        String sql = """
            SELECT NVL(SUM(f.nbLocations), 0)
            FROM FAIT_LOCATION f
            JOIN DIM_CLIENT c
                ON f.idDimClient = c.idDimClient
            JOIN DIM_TEMPS t
                ON f.idDimTemps = t.idDimTemps
            WHERE (? = 'Tous' OR c.groupeAge = ?)
              AND (? = 'Tous' OR c.province = ?)
              AND (? = 'Tous' OR t.jourSemaine = ?)
              AND (? = 'Tous' OR t.moisAnnee = ?)
            """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, groupeAge);
            ps.setString(2, groupeAge);

            ps.setString(3, province);
            ps.setString(4, province);

            ps.setString(5, jour);
            ps.setString(6, jour);

            ps.setString(7, mois);
            ps.setString(8, mois);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
        }

        return 0;
    }
}

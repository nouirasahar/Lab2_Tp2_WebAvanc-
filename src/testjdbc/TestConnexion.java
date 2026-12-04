package testjdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class TestConnexion {

    public static void main(String[] args) throws Exception {

        // Informations de connexion à MySQL
        String url = "jdbc:mysql://localhost:3306/";
        String user = "root";
        String password = "MYSQL123";

        // Chargement du pilote JDBC
        Class.forName("com.mysql.cj.jdbc.Driver");

        // Connexion et exécution d'une requête SQL
        try (Connection con =
                DriverManager.getConnection(url, user, password);

             Statement st = con.createStatement();

             ResultSet rs = st.executeQuery(
                 "SELECT 1 AS resultat, VERSION() AS version")) {

            // Vérification du résultat
            if (rs.next() && rs.getInt("resultat") == 1) {

                System.out.println("Connexion JDBC reussie !");
                System.out.println("MySQL : " + rs.getString("version"));
                System.out.println("SELECT 1 : OK");
            }
        }
    }
}
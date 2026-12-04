package testjdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.PreparedStatement;

public class TestJDBC {

    public static void main(String[] args) {

        // Parametres de connexion
        String url = "jdbc:mysql://localhost:3306/isimm_lab2";
        String user = "root";
        String password = "MYSQL123";

        try (Connection con = DriverManager.getConnection(
                url, user, password)) {

            System.out.println("Connexion reussie !");

            // ==========================================
            // 1. SELECT : Afficher tous les etudiants
            // ==========================================

            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(
                         "SELECT * FROM students")) {

                System.out.println("\n--- Liste des etudiants ---");

                while (rs.next()) {

                    System.out.println(
                        rs.getInt("id") + " | "
                        + rs.getString("name") + " | "
                        + rs.getString("section") + " | "
                        + rs.getDouble("grade")
                    );
                }
            }

            // ==========================================
            // 2. SELECT : Filtrer les etudiants GL
            // ==========================================

            String sql = "SELECT * FROM students WHERE section = ?";

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, "GL");

                try (ResultSet rsGL = ps.executeQuery()) {

                    System.out.println(
                        "\n--- Etudiants de la section GL ---"
                    );

                    while (rsGL.next()) {

                        System.out.println(
                            rsGL.getInt("id") + " | "
                            + rsGL.getString("name") + " | "
                            + rsGL.getString("section") + " | "
                            + rsGL.getDouble("grade")
                        );
                    }
                }
            }

            // ==========================================
            // 3. INSERT : Ajouter un nouvel etudiant
            // ==========================================

            String sqlInsert =
                "INSERT INTO students (name, section, grade) "
                + "SELECT ?, ?, ? FROM DUAL "
                + "WHERE NOT EXISTS "
                + "(SELECT 1 FROM students WHERE name = ?)";

            try (PreparedStatement psInsert =
                    con.prepareStatement(sqlInsert)) {

                psInsert.setString(1, "Ahmed");
                psInsert.setString(2, "GL");
                psInsert.setDouble(3, 16.5);
                psInsert.setString(4, "Ahmed");

                int lignes = psInsert.executeUpdate();

                System.out.println("\n--- Insertion ---");

                if (lignes > 0) {
                    System.out.println("Etudiant ajoute : Ahmed");
                } else {
                    System.out.println("Ahmed existe deja.");
                }

                System.out.println("Lignes affectees : " + lignes);
            }

            // ==========================================
            // 4. UPDATE : Modifier la note d'Ahmed
            // ==========================================

            String sqlUpdate =
                "UPDATE students SET grade = ? WHERE name = ?";

            try (PreparedStatement psUpdate =
                    con.prepareStatement(sqlUpdate)) {

                psUpdate.setDouble(1, 18.0);
                psUpdate.setString(2, "Ahmed");

                int lignes = psUpdate.executeUpdate();

                System.out.println("\n--- Modification ---");
                System.out.println("Nouvelle note d'Ahmed : 18.0");
                System.out.println("Lignes affectees : " + lignes);
            }

            // ==========================================
            // 5. DELETE : Supprimer Ahmed
            // ==========================================

            String sqlDelete =
                "DELETE FROM students WHERE name = ?";

            try (PreparedStatement psDelete =
                    con.prepareStatement(sqlDelete)) {

                psDelete.setString(1, "Ahmed");

                int lignes = psDelete.executeUpdate();

                System.out.println("\n--- Suppression ---");
                System.out.println("Lignes supprimees : " + lignes);
            }

            // ==========================================
            // 6. Affichage final de la table
            // ==========================================

            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(
                         "SELECT * FROM students")) {

                System.out.println("\n--- Liste finale ---");

                while (rs.next()) {

                    System.out.println(
                        rs.getInt("id") + " | "
                        + rs.getString("name") + " | "
                        + rs.getString("section") + " | "
                        + rs.getDouble("grade")
                    );
                }
            }

        } catch (SQLException e) {

            System.out.println("Erreur SQL :");
            System.out.println(e.getMessage());
        }
    }
}
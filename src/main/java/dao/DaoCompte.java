package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import entities.Compte;

public class DaoCompte {
    private static final String URL = "jdbc:mysql://localhost:3306/soabanque";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public List<Compte> getAllComptes() {
        List<Compte> comptes = new ArrayList<>();
        String query = "SELECT * FROM comptes";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Compte compte = new Compte();
                compte.setNumCompte(rs.getInt("numero"));
                compte.setSolde(rs.getDouble("solde"));
                compte.setDateCreation(rs.getDate("date_creation"));
                comptes.add(compte);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return comptes;
    }

    public Compte getCompteByNumero(int num) {
        String query = "SELECT * FROM comptes WHERE numero = ?";
        Compte compte = null;

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, num);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    compte = new Compte();
                    compte.setNumCompte(rs.getInt("numcompte"));
                    compte.setSolde(rs.getDouble("solde"));
                    compte.setDateCreation(rs.getDate("datecreation"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return compte;
    }
}
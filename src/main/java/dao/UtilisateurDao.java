package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import beans.Utilisateur;


public class UtilisateurDao
{
	// -----------------------------------------------------------------------
	// Ajouter
	// -----------------------------------------------------------------------
	public static boolean ajouter(Utilisateur utilisateur)
	{
		String sql = "INSERT INTO utilisateurs (nom, prenom, login, password) VALUES (?, ?, ?, ?)";

		try (Connection conn = DBConnection.getConnection();
			 PreparedStatement ps = conn.prepareStatement(sql))
		{
			ps.setString(1, utilisateur.getNom());
			ps.setString(2, utilisateur.getPrenom());
			ps.setString(3, utilisateur.getLogin());
			ps.setString(4, utilisateur.getPassword());

			return ps.executeUpdate() > 0;
		}
		catch (SQLException e)
		{
			e.printStackTrace();
			return false;
		}
	}

	// -----------------------------------------------------------------------
	// Lister tous
	// -----------------------------------------------------------------------
	public static ArrayList<Utilisateur> lister()
	{
		ArrayList<Utilisateur> liste = new ArrayList<>();
		String sql = "SELECT id, nom, prenom, login, password FROM utilisateurs ORDER BY id";

		try (Connection conn = DBConnection.getConnection();
			 PreparedStatement ps = conn.prepareStatement(sql);
			 ResultSet rs = ps.executeQuery())
		{
			while (rs.next())
			{
				liste.add(new Utilisateur(
					rs.getInt("id"),
					rs.getString("nom"),
					rs.getString("prenom"),
					rs.getString("login"),
					rs.getString("password")
				));
			}
		}
		catch (SQLException e)
		{
			e.printStackTrace();
		}

		return liste;
	}

	// -----------------------------------------------------------------------
	// Obtenir un utilisateur par id
	// -----------------------------------------------------------------------
	public static Utilisateur get(int id)
	{
		String sql = "SELECT id, nom, prenom, login, password FROM utilisateurs WHERE id = ?";

		try (Connection conn = DBConnection.getConnection();
			 PreparedStatement ps = conn.prepareStatement(sql))
		{
			ps.setInt(1, id);

			try (ResultSet rs = ps.executeQuery())
			{
				if (rs.next())
				{
					return new Utilisateur(
						rs.getInt("id"),
						rs.getString("nom"),
						rs.getString("prenom"),
						rs.getString("login"),
						rs.getString("password")
					);
				}
			}
		}
		catch (SQLException e)
		{
			e.printStackTrace();
		}

		return null;
	}

	// -----------------------------------------------------------------------
	// Modifier
	// -----------------------------------------------------------------------
	public static boolean modifier(Utilisateur utilisateur)
	{
		String sql = "UPDATE utilisateurs SET nom = ?, prenom = ?, login = ?, password = ? WHERE id = ?";

		try (Connection conn = DBConnection.getConnection();
			 PreparedStatement ps = conn.prepareStatement(sql))
		{
			ps.setString(1, utilisateur.getNom());
			ps.setString(2, utilisateur.getPrenom());
			ps.setString(3, utilisateur.getLogin());
			ps.setString(4, utilisateur.getPassword());
			ps.setInt(5, utilisateur.getId());

			return ps.executeUpdate() > 0;
		}
		catch (SQLException e)
		{
			e.printStackTrace();
			return false;
		}
	}

	// -----------------------------------------------------------------------
	// Supprimer
	// -----------------------------------------------------------------------
	public static boolean supprimer(int id)
	{
		String sql = "DELETE FROM utilisateurs WHERE id = ?";

		try (Connection conn = DBConnection.getConnection();
			 PreparedStatement ps = conn.prepareStatement(sql))
		{
			ps.setInt(1, id);

			return ps.executeUpdate() > 0;
		}
		catch (SQLException e)
		{
			e.printStackTrace();
			return false;
		}
	}
}

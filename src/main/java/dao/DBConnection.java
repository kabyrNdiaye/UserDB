package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DBConnection
{
	private static final String DRIVER   = "com.mysql.cj.jdbc.Driver";
	private static final String URL      = "jdbc:mysql://localhost:3306/gestusers?useSSL=false&serverTimezone=UTC";
	private static final String USER     = "root";
	private static final String PASSWORD = "";

	static
	{
		try
		{
			Class.forName(DRIVER);
		}
		catch (ClassNotFoundException e)
		{
			throw new RuntimeException("Driver MySQL introuvable : " + e.getMessage(), e);
		}
	}

	
	public static Connection getConnection() throws SQLException
	{
		return DriverManager.getConnection(URL, USER, PASSWORD);
	}
}

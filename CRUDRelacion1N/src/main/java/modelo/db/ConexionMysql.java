package modelo.db;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;

public class ConexionMysql {

	public static Connection getConnection() {

		Connection connection = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver").getDeclaredConstructor().newInstance();

			String url = "jdbc:mysql://localhost:8080/bd_colegio?useSSL=false&serverTimezone=UTC-5&allowPublicKeyRetrieval=true";
			String user = "root";
			String password = "Yprogramacion2025@";

			connection = DriverManager.getConnection(url, user, password);

		} catch (Exception e) {
			System.out.println("ERROR conexión: " + e.getMessage());
		}

		return connection;

	}

	public static void close(CallableStatement callableStatement) {

		if (callableStatement != null) {
			try {
				callableStatement.close();
			} catch (Exception e) {
				e.printStackTrace(System.out);
			}
		}

	}

	public static void close(Connection connection) {

		if (connection != null) {
			try {
				connection.close();
			} catch (Exception e) {
				e.printStackTrace(System.out);
			}
		}

	}

	public static void close(ResultSet resultSet) {

		if (resultSet != null) {
			try {
				resultSet.close();
			} catch (Exception e) {
				e.printStackTrace(System.out);
			}
		}

	}

}

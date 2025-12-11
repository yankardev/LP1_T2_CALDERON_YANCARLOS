package modelo.dao.mysql;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import dto.Categoria;
import modelo.dao.CategoriaDao;
import modelo.db.ConexionMysql;

public class CategoriaDaoImpl implements CategoriaDao {

	@Override
	public List<Categoria> listar() {

		List<Categoria> categorias = new ArrayList<Categoria>();

		Connection connection = null;
		CallableStatement statement = null;
		ResultSet rs = null;

		try {

			connection = ConexionMysql.getConnection();
			statement = connection.prepareCall("{ call sp_listar_categorias()}");

			rs = statement.executeQuery();
			while (rs.next()) {
				Categoria categoria = new Categoria();
				categoria.setIdCategoria(rs.getInt("id_categoria"));
				categoria.setNombre(rs.getString("nombre"));
				categoria.setEstado(rs.getString("estado"));
				categoria.setFechaCreacion(rs.getDate("fecha_creacion"));
				categoria.setFechaModificacion(rs.getDate("fecha_modificacion"));

				categorias.add(categoria);

			}

		} catch (Exception e) {
			e.printStackTrace(System.out);
		} finally {
			ConexionMysql.close(rs);
			ConexionMysql.close(statement);
			ConexionMysql.close(connection);
		}

		return categorias;
	}

}

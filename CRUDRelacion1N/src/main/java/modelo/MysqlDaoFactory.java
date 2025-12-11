package modelo;

import modelo.dao.CategoriaDao;
import modelo.dao.ProductoDao;
import modelo.dao.mysql.CategoriaDaoImpl;
import modelo.dao.mysql.ProductoDaoImpl;

public class MysqlDaoFactory extends DAOFactory {

	@Override
	public ProductoDao getProductoDao() {
		return new ProductoDaoImpl();
	}

	@Override
	public CategoriaDao getCategoriaDao() {
		return new CategoriaDaoImpl();
	}

}

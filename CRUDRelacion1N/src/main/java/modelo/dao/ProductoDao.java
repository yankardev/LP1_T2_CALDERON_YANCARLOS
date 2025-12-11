package modelo.dao;

import java.util.List;

import dto.Producto;

public interface ProductoDao {

	public List<Producto> listar();

	public Producto obtener(int idProducto);

	public boolean insertar(Producto producto);

	public boolean actualizar(Producto producto);

	public boolean eliminar(int idProducto);

}

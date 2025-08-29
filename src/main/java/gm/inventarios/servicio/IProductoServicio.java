package gm.inventarios.servicio;

import gm.inventarios.modelos.Producto;

import java.util.List;

public interface IProductoServicio {
    List<Producto> listarProdcutos();
    Producto buscarProductoPorId(Integer idProducto);
    Producto guardarProducto(Producto producto);
    void eliminarProductoPorId(Integer idProducto);
}

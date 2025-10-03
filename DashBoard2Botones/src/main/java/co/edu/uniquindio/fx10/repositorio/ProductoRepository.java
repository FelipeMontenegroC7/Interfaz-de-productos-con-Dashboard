package co.edu.uniquindio.fx10.repositorio;

import co.edu.uniquindio.fx10.modelo.Producto;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 * Repositorio centralizado para gestionar los productos
 * Singleton para garantizar una única instancia en toda la aplicación
 */
public class ProductoRepository {
    private static ProductoRepository instancia;
    private final ObservableList<Producto> productos;

    private ProductoRepository() {
        System.out.println("[DEBUG_LOG] ProductoRepository: inicializando repositorio y cargando datos de ejemplo");
        productos = FXCollections.observableArrayList();
        cargarDatosEjemplo();
        System.out.println("[DEBUG_LOG] ProductoRepository: productos iniciales=" + productos.size());
    }

    /**
     * Obtiene la instancia única del repositorio
     */
    public static ProductoRepository getInstancia() {
        if (instancia == null) {
            System.out.println("[DEBUG_LOG] ProductoRepository.getInstancia: creando nueva instancia");
            instancia = new ProductoRepository();
        }
        return instancia;
    }

    /**
     * Carga algunos productos de ejemplo
     */
    private void cargarDatosEjemplo() {
        productos.add(new Producto("P001", "Laptop Dell", "Laptop Dell Inspiron 15", 1200.00, 10));
        productos.add(new Producto("P002", "Mouse Logitech", "Mouse inalámbrico Logitech MX Master", 89.99, 25));
        productos.add(new Producto("P003", "Teclado Mecánico", "Teclado mecánico RGB", 150.00, 15));
    }

    /**
     * Obtiene todos los productos
     */
    public ObservableList<Producto> getProductos() {
        return productos;
    }

    /**
     * Agrega un nuevo producto
     */
    public void agregarProducto(Producto producto) {
        productos.add(producto);
        System.out.println("[DEBUG_LOG] ProductoRepository.agregarProducto: agregado producto codigo=" + producto.getCodigo() + ", total=" + productos.size());
    }

    /**
     * Elimina un producto
     */
    public boolean eliminarProducto(Producto producto) {
        boolean eliminado = productos.remove(producto);
        System.out.println("[DEBUG_LOG] ProductoRepository.eliminarProducto: codigo=" + (producto != null ? producto.getCodigo() : "null") + ", resultado=" + eliminado + ", total=" + productos.size());
        return eliminado;
    }

    /**
     * Busca un producto por código
     */
    public Producto buscarPorCodigo(String codigo) {
        Producto resultado = productos.stream()
                .filter(p -> p.getCodigo().equals(codigo))
                .findFirst()
                .orElse(null);
        System.out.println("[DEBUG_LOG] ProductoRepository.buscarPorCodigo: codigo=" + codigo + ", encontrado=" + (resultado != null));
        return resultado;
    }

    /**
     * Obtiene la cantidad de productos
     */
    public int getCantidadProductos() {
        return productos.size();
    }
}


package co.edu.uniquindio.fx10.controlador;

import co.edu.uniquindio.fx10.modelo.Producto;
import co.edu.uniquindio.fx10.repositorio.ProductoRepository;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;

public class FormularioProductoController {

    @FXML
    private VBox root;

    @FXML
    private TextField txtCodigo;

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtDescripcion;

    @FXML
    private TextField txtPrecio;

    @FXML
    private TextField txtStock;

    @FXML
    private Button btnGuardar;

    private ProductoRepository productoRepository;

    @FXML
    public void initialize() {
        System.out.println("[DEBUG_LOG] FormularioProductoController.initialize: obteniendo instancia de ProductoRepository");
        productoRepository = ProductoRepository.getInstancia();
    }

    @FXML
    private void onGuardarProducto() {
        System.out.println("[DEBUG_LOG] FormularioProductoController.onGuardarProducto: intentando guardar producto");
        if (!validarCampos()) {
            System.out.println("[DEBUG_LOG] FormularioProductoController.onGuardarProducto: validación fallida");
            return;
        }

        try {
            String codigo = txtCodigo.getText().trim();
            String nombre = txtNombre.getText().trim();
            String descripcion = txtDescripcion.getText().trim();
            double precio = Double.parseDouble(txtPrecio.getText().trim());
            int stock = Integer.parseInt(txtStock.getText().trim());
            System.out.println("[DEBUG_LOG] FormularioProductoController.onGuardarProducto: datos capturados codigo=" + codigo + ", nombre=" + nombre + ", precio=" + precio + ", stock=" + stock);

            if (productoRepository.buscarPorCodigo(codigo) != null) {
                System.out.println("[DEBUG_LOG] FormularioProductoController.onGuardarProducto: código duplicado " + codigo);
                mostrarAlerta("Error", "Ya existe un producto con ese código", Alert.AlertType.ERROR);
                return;
            }

            Producto nuevoProducto = new Producto(codigo, nombre, descripcion, precio, stock);
            productoRepository.agregarProducto(nuevoProducto);
            System.out.println("[DEBUG_LOG] FormularioProductoController.onGuardarProducto: producto agregado correctamente");

            mostrarAlerta("Éxito", "Producto creado correctamente", Alert.AlertType.INFORMATION);

            volverAlDashboard();

        } catch (NumberFormatException e) {
            System.out.println("[DEBUG_LOG] FormularioProductoController.onGuardarProducto: NumberFormatException - " + e.getMessage());
            mostrarAlerta("Error", "El precio y stock deben ser valores numéricos válidos", Alert.AlertType.ERROR);
        }
    }


    @FXML
    private void onVolverDashboard() {
        System.out.println("[DEBUG_LOG] FormularioProductoController.onVolverDashboard: regresando al dashboard");
        volverAlDashboard();
    }

    private void volverAlDashboard() {
        AnchorPane contenedor = (AnchorPane) root.getParent();
        if (contenedor != null) {
            System.out.println("[DEBUG_LOG] FormularioProductoController.volverAlDashboard: limpiando contenedor");
            contenedor.getChildren().clear();
        }
    }


    private boolean validarCampos() {
        if (txtCodigo.getText().trim().isEmpty()) {
            mostrarAlerta("Error de validación", "El código es obligatorio", Alert.AlertType.WARNING);
            return false;
        }
        if (txtNombre.getText().trim().isEmpty()) {
            mostrarAlerta("Error de validación", "El nombre es obligatorio", Alert.AlertType.WARNING);
            return false;
        }
        if (txtDescripcion.getText().trim().isEmpty()) {
            mostrarAlerta("Error de validación", "La descripción es obligatoria", Alert.AlertType.WARNING);
            return false;
        }
        if (txtPrecio.getText().trim().isEmpty()) {
            mostrarAlerta("Error de validación", "El precio es obligatorio", Alert.AlertType.WARNING);
            return false;
        }
        if (txtStock.getText().trim().isEmpty()) {
            mostrarAlerta("Error de validación", "El stock es obligatorio", Alert.AlertType.WARNING);
            return false;
        }
        return true;
    }

    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}


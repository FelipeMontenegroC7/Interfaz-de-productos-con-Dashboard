package co.edu.uniquindio.fx10.controlador;

import javafx.collections.ListChangeListener;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;

public class DashboardController {

    @FXML
    private AnchorPane contenedorCentral;

    @FXML
    private Button btnListado;

    @FXML
    private Button btnFormulario;

    @FXML
    private Button btnVolverDashboardTop;

    @FXML
    public void initialize() {
        System.out.println("[DEBUG_LOG] DashboardController.initialize: inicializando y configurando listener de contenedorCentral");
        contenedorCentral.getChildren().addListener((ListChangeListener<Node>) change -> {
            System.out.println("[DEBUG_LOG] DashboardController: cambio en contenedorCentral, actualizando barra superior");
            updateTopBar();
        });
        updateTopBar();
    }

    @FXML
    private void abrirListadoProducto() throws IOException {
        System.out.println("[DEBUG_LOG] DashboardController.abrirListadoProducto: cargando ListadoProducto.fxml");
        Node node = FXMLLoader.load(getClass().getResource("/co/edu/uniquindio/fx10/vista/ListadoProducto.fxml"));
        contenedorCentral.getChildren().setAll(node);
        updateTopBar();
    }

    @FXML
    private void abrirFormularioProducto() throws IOException {
        System.out.println("[DEBUG_LOG] DashboardController.abrirFormularioProducto: cargando FormularioProducto.fxml");
        Node node = FXMLLoader.load(getClass().getResource("/co/edu/uniquindio/fx10/vista/FormularioProducto.fxml"));
        contenedorCentral.getChildren().setAll(node);
        updateTopBar();
    }

    @FXML
    private void volverAlDashboard() {
        System.out.println("[DEBUG_LOG] DashboardController.volverAlDashboard: limpiando contenedor central");
        contenedorCentral.getChildren().clear();
        updateTopBar();
    }

    private void updateTopBar() {
        boolean hayVistaActiva = !contenedorCentral.getChildren().isEmpty();
        System.out.println("[DEBUG_LOG] DashboardController.updateTopBar: hayVistaActiva=" + hayVistaActiva);
        btnListado.setVisible(!hayVistaActiva);
        btnListado.setManaged(!hayVistaActiva);

        btnFormulario.setVisible(!hayVistaActiva);
        btnFormulario.setManaged(!hayVistaActiva);

        btnVolverDashboardTop.setVisible(hayVistaActiva);
        btnVolverDashboardTop.setManaged(hayVistaActiva);
    }
}

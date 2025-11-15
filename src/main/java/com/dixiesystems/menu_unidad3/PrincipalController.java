package com.dixiesystems.menu_unidad3;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

public class PrincipalController {
    @FXML
    Stage stage = new Stage();


    @FXML
    protected void onTiposOptimizacion() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(PrincipalController.class.getResource("/com/dixiesystems/menu_unidad3/optimizacion-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("Tipos Optimización");
        stage.setScene(scene);
        stage.show();
    }
    @FXML
    protected void onMirilla() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(PrincipalController.class.getResource("/com/dixiesystems/menu_unidad3/mirilla-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("Mirilla");
        stage.setScene(scene);
        stage.show();
    }
    @FXML
    protected void onGlobales() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(PrincipalController.class.getResource("/com/dixiesystems/menu_unidad3/globales-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("Globales");
        stage.setScene(scene);
        stage.show();
    }
    @FXML
    protected void onLocales() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(PrincipalController.class.getResource("/com/dixiesystems/menu_unidad3/hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("Locales");
        stage.setScene(scene);
        stage.show();
    }
    @FXML
    protected void onCostoEjecucion() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(PrincipalController.class.getResource("/com/dixiesystems/menu_unidad3/CostoEjecucion-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("Locales");
        stage.setScene(scene);
        stage.show();
    }
    @FXML
    protected void onAreaRectangulo() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(PrincipalController.class.getResource("/com/dixiesystems/menu_unidad3/AreaRectangulo-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("Locales");
        stage.setScene(scene);
        stage.show();
    }
    @FXML
    protected void onFlujoDeDatos() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(PrincipalController.class.getResource("/com/dixiesystems/menu_unidad3/FlujoDeDatos-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("Fluo de Datos");
        stage.setScene(scene);
        stage.show();
    }
    @FXML
    protected void onCiclos() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(PrincipalController.class.getResource("/com/dixiesystems/menu_unidad3/Ciclo-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("Ciclos");
        stage.setScene(scene);
        stage.show();
    }
}
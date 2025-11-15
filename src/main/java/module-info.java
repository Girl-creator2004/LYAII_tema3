module com.dixiesystems.menu_unidad3 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.dixiesystems.menu_unidad3 to javafx.fxml;
    exports com.dixiesystems.menu_unidad3;
}
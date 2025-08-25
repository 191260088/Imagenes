module com.cinthiasystems.imagenes {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.cinthiasystems.imagenes to javafx.fxml;
    exports com.cinthiasystems.imagenes;
    exports com.cinthiasystems.imagenes.Controller;
    opens com.cinthiasystems.imagenes.Controller to javafx.fxml;
}
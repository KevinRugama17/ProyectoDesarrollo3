module com.mycompany.proyectofinalcapa8 {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.proyectofinalcapa8 to javafx.fxml;
    exports com.mycompany.proyectofinalcapa8;
}

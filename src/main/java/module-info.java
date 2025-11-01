module com.example.autoride {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.autoride to javafx.fxml;
    exports com.example.autoride;
}
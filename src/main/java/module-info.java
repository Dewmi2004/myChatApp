module lk.ijse.mychatapp {
    requires javafx.controls;
    requires javafx.fxml;


    opens lk.ijse.mychatapp to javafx.fxml;
    exports lk.ijse.mychatapp;
}
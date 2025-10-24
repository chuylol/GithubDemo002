module com.example.githubdemo002 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.githubdemo002 to javafx.fxml;
    exports com.example.githubdemo002;
}
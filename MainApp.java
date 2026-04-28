package application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {
            // Load the Genres FXML by default (from Task Two)
            // Replace "GenresView.fxml" with "MoviesView.fxml" or "CustomersView.fxml" to test other screens
            Parent root = FXMLLoader.load(getClass().getResource("GenresView.fxml"));

            // Set the "better look and feel" Scene
            Scene scene = new Scene(root);

            // Setting the title based on the system name
            primaryStage.setTitle("The Video Library Rentals System");
            primaryStage.setScene(scene);
            primaryStage.show();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        // Launches the JavaFX application environment
        launch(args);
    }
}

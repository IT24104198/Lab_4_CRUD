package app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/student_form.fxml"));
        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Student Form!");
        primaryStage.sizeToScene();      // shrink-wrap window to content
        primaryStage.setResizable(false); // optional: prevent extra space
        primaryStage.show();

    }

    public static void main(String[] args) {
        launch(args);
    }
}

import java.awt.Color;

import javafx.application.*;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import javafx.scene.layout.Border;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderStrokeStyle;
import javafx.scene.layout.BorderWidths;
import javafx.scene.layout.CornerRadii;





public class ui extends Application {

    public static void main(String[] args){
        System.out.println("das ist ein test");
        //initiates start-process
        launch(args);
    }

    @Override
    public void start(Stage primaryStage){
        //sets title of the given stage
        primaryStage.setTitle("HALLLOOOO");

        //creates button within the stage and gives it a title aswell
        Button btn = new Button();
        btn.setText("this is button");
        //creates an eventlistenr for the button that triggers an exit-function
        btn.setOnAction( (event) -> Platform.exit());

        //creates Label for number
        //creates Border for label
        Label numLab = new Label();
        numLab.setStyle("-fx-border-color: red; -fx-border-width: 2px;-fx-border-padding: 30px;");
        int rando = 0;
        numLab.setText(String.valueOf(rando));

        //creates an elemente-grid(?)
        //stack --> arranges the elements above eachother
        var root = new StackPane();
        VBox numGen = new VBox();

        numGen.getChildren().add(numLab);
        numGen.getChildren().add(btn);
        numGen.setAlignment(Pos.CENTER);
        numGen.setSpacing(20);

        root.getChildren().add(numGen);

        //SOOOOOO HIER GIT TEST
        //gives scene-graph to primaryStage
        //initialises primaryStage with range
        primaryStage.setScene(new Scene(root, 800, 800));
        primaryStage.show();
    }
}

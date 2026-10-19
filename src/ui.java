import java.awt.Color;

import javafx.application.*;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import javafx.scene.layout.Border;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderStrokeStyle;
import javafx.scene.layout.BorderWidths;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Paint;





public class ui extends Application {

    public static void main(String[] args){
        System.out.println("das ist ein test");
        // initiates start-process
        launch(args);
    }

    @Override
    public void start(Stage primaryStage){
        // sets title of the given stage
        int[] rando = new int[1];
        primaryStage.setTitle("NUMBERGENERATOR");


        // creates LABEL for number
        // creates Border for label
        String numConf = "-fx-border-color : red;" +
                         "-fx-border-width: 2px;" +
                         "-fx-padding: 20px;" +
                         "-fx-font-size: 24px;" +
                         "-fx-text-fill: #FF0000;" +
                         "-fx-background-radius : 20px;" +
                         "-fx-background-color : #4A4A4A;" +
                         "-fx-border-radius : 20";
        Label numLab = new Label();
        numLab.setStyle(numConf);
        numLab.setText(String.valueOf(rando[0]));

        // creates a SLIDER that defines the intervall
        Slider sld = new Slider(0, 100.0, 0);
        sld.setShowTickLabels(true);
        sld.setShowTickMarks(true);
        sld.setMajorTickUnit(10.0);
        sld.setBlockIncrement(1.0);
        sld.setStyle("-fx-track-color: #2D819D; -fx-thumb-color: #FFA1A1;");


        // creates BUTTON within the stage and gives it a title aswell
        String buttonConf = "-fx-border-color: red;" +
                            "-fx-border-width: 2px;" +
                            "-fx-padding: 10px;" +
                            "-fx-font-size : 16px;" +
                            "-fx-background-color : #4A4A4A;" +
                            "-fx-text-fill: #FF0000;" +
                            "-fx-background-radius : 20px;" +
                            "-fx-border-radius : 20";
        Button btn = new Button();
        btn.setText("Generate");
        btn.setStyle(buttonConf);
        // creates an eventlistenr for the button that triggers an exit-function
        btn.setOnAction( (event) -> refresh(rando, numLab, sld.getValue()));



        // stack --> arranges the elements above eachother
        // LAYERED-PANE AS PARENT OF STACKPANE AND BOXES?
        var root = new StackPane();
        VBox numGen = new VBox();
        HBox conf = new HBox();
        // VBox styling and children-setting
        numGen.getChildren().add(numLab);
        numGen.getChildren().add(btn);
        numGen.setAlignment(Pos.CENTER);
        numGen.setMaxWidth(200);
        numGen.setSpacing(40);
        numGen.setStyle(" -fx-background-color : #303030;");

        // HBox children and styling
        conf.setMaxHeight(200);
        conf.setStyle(" -fx-background-color : #303030");
        conf.getChildren().add(sld);
        conf.setAlignment(Pos.CENTER);

        // Stackpane-styling
        root.setStyle("-fx-background-color : #303030");
        root.getChildren().add(numGen);
        root.getChildren().add(conf);
        root.setAlignment(conf, Pos.BOTTOM_CENTER);

        // gives scene-graph to primaryStage
        // initialises primaryStage with range
        Scene scene = new Scene(root, 800.0, 800.0, javafx.scene.paint.Color.BLACK);
        primaryStage.setScene(scene);
        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());
        primaryStage.show();
    }

    public void refresh(int[] num, Label numLab, double sldVal){
        num[0] = (int)(Math.random() * (int)sldVal + 1);
        numLab.setText(String.valueOf(num[0]));

    }
}

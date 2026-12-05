/*
 * Name: Amaizo
 * Date: December 4, 2026
 * Assignment: Module 1 - Water Heating Energy
 * Course: CSD402
 * Description: JavaFX calculator for the energy (Joules) needed to heat
 *              water from an initial to a final temperature.
 */
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class WaterHeatingEnergy extends Application {

    private static final double SPECIFIC_HEAT = 4184; // J/(kg*°C)

    @Override
    public void start(Stage primaryStage) {
        TextField massField = new TextField();
        TextField initialField = new TextField();
        TextField finalField = new TextField();
        Label resultLabel = new Label();

        massField.setPromptText("e.g. 2.5");
        initialField.setPromptText("e.g. 20");
        finalField.setPromptText("e.g. 80");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(15));
        grid.add(new Label("Amount of water (kg):"), 0, 0);
        grid.add(massField, 1, 0);
        grid.add(new Label("Initial temperature (°C):"), 0, 1);
        grid.add(initialField, 1, 1);
        grid.add(new Label("Final temperature (°C):"), 0, 2);
        grid.add(finalField, 1, 2);

        Button calcButton = new Button("Calculate");
        calcButton.setOnAction(e -> {
            try {
                double mass = Double.parseDouble(massField.getText().trim());
                double initial = Double.parseDouble(initialField.getText().trim());
                double fin = Double.parseDouble(finalField.getText().trim());

                if (mass < 0) {
                    resultLabel.setText("Mass cannot be negative.");
                    return;
                }

                double q = mass * (fin - initial) * SPECIFIC_HEAT;
                resultLabel.setText(String.format(
                        "Energy needed: %,.2f Joules", q));
            } catch (NumberFormatException ex) {
                resultLabel.setText("Please enter valid numbers in all fields.");
            }
        });

        VBox root = new VBox(15, grid, calcButton, resultLabel);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(10));

        primaryStage.setTitle("Water Heating Energy Calculator");
        primaryStage.setScene(new Scene(root, 400, 250));
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

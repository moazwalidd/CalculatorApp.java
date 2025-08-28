package com.example.calc;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class CalculatorApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        TextField num1Field = new TextField();
        TextField num2Field = new TextField();
        Label resultLabel = new Label("Result: ");

        Button addButton = new Button("Add");
        Button subButton = new Button("Subtract");

        addButton.setOnAction(e -> {
            try {
                double n1 = Double.parseDouble(num1Field.getText());
                double n2 = Double.parseDouble(num2Field.getText());
                resultLabel.setText("Result: " + (n1 + n2));
            } catch (NumberFormatException ex) {
                resultLabel.setText("Error: Enter valid numbers!");
            }
        });

        subButton.setOnAction(e -> {
            try {
                double n1 = Double.parseDouble(num1Field.getText());
                double n2 = Double.parseDouble(num2Field.getText());
                resultLabel.setText("Result: " + (n1 - n2));
            } catch (NumberFormatException ex) {
                resultLabel.setText("Error: Enter valid numbers!");
            }
        });

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.add(new Label("Number 1:"), 0, 0);
        grid.add(num1Field, 1, 0);
        grid.add(new Label("Number 2:"), 0, 1);
        grid.add(num2Field, 1, 1);
        grid.add(addButton, 0, 2);
        grid.add(subButton, 1, 2);
        grid.add(resultLabel, 0, 3, 2, 1);

        primaryStage.setScene(new Scene(grid, 320, 200));
        primaryStage.setTitle("Simple Calculator");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

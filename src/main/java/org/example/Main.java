package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.Optional;


public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Ejercicio 21 - Dialogo de entrada de texto");

        Button pedirTextoButton = new Button("Introducir texto");

        // Al pulsar se abre un TextInputDialog (dialogo con campo de texto)
        pedirTextoButton.setOnAction(event -> pedirTexto());

        VBox vbox = new VBox(pedirTextoButton);
        vbox.setSpacing(10);
        vbox.setStyle("-fx-padding: 20;");

        Scene scene = new Scene(vbox, 280, 100);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void pedirTexto() {
        // TextInputDialog es un dialogo estandar con un campo TextField
        TextInputDialog dialogo = new TextInputDialog();
        dialogo.setTitle("Entrada de texto");
        dialogo.setHeaderText("Escribe algo:");
        dialogo.setContentText("Texto:");

        // showAndWait() devuelve un Optional con el texto, o vacio si se cancelo
        Optional<String> resultado = dialogo.showAndWait();

        if (resultado.isPresent()) {
            System.out.println("Texto ingresado: " + resultado.get());
        } else {
            System.out.println("El usuario canceló el diálogo.");
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
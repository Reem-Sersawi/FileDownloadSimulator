/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 *
 * @author TOP
 */
public class MainApp extends Application { 
    @Override
    public void start(Stage primaryStage) throws Exception {
        // تحميل ملف FXML من نفس المجلد (application)
        Parent root = FXMLLoader.load(getClass().getResource("download_view.fxml"));
        
        Scene scene = new Scene(root, 700, 600);
        
        // تحميل ملف CSS من نفس المجلد
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
        
        primaryStage.setTitle("📥 File Download Simulator");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}

package application;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;

import java.net.URL;
import java.util.ResourceBundle;

public class DownloadController implements Initializable {
    
    @FXML private ProgressBar progressBar1;
    @FXML private ProgressBar progressBar2;
    @FXML private ProgressBar progressBar3;
    @FXML private ProgressBar globalProgress;
    
    @FXML private Label file1Status;
    @FXML private Label file2Status;
    @FXML private Label file3Status;
    @FXML private Label file1Percent;
    @FXML private Label file2Percent;
    @FXML private Label file3Percent;
    @FXML private Label globalStatus;
    
    @FXML private Button startButton;
    @FXML private Button resetButton;
    
    private DownloadTask task1;
    private DownloadTask task2;
    private DownloadTask task3;
    
    private int completedCount = 0;
    
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        setupInitialState();
    }
    
    private void setupInitialState() {
        globalStatus.setText("اضغط 'بدء التحميل' لتحميل الملفات");
        globalProgress.setProgress(0.0);
    }
    
    @FXML
    private void handleStartDownload() {
        startButton.setDisable(true);
        resetButton.setDisable(false);
        completedCount = 0;
        
        task1 = new DownloadTask(1, progressBar1, file1Status, file1Percent, this::onFileComplete);
        task2 = new DownloadTask(2, progressBar2, file2Status, file2Percent, this::onFileComplete);
        task3 = new DownloadTask(3, progressBar3, file3Status, file3Percent, this::onFileComplete);
        
        task1.start();
        task2.start();
        task3.start();
        
        // ← التعديل الثاني: حذف startGlobalProgressMonitor() وتحديث الـ global من onFileComplete
        globalStatus.setText("📥 جاري تحميل 3 ملفات...");
    }
    
    // ← التعديل الثاني: onFileComplete تتولى تحديث globalProgress مباشرة
    private void onFileComplete() {
        Platform.runLater(() -> {
            completedCount++;
            
            double total = 0;
            if (task1 != null) total += task1.getProgress();
            if (task2 != null) total += task2.getProgress();
            if (task3 != null) total += task3.getProgress();
            
            double avg = total / 3.0;
            globalProgress.setProgress(avg);
            
            if (completedCount == 3) {
                globalStatus.setText("✅ اكتمل تحميل جميع الملفات بنجاح!");
                startButton.setDisable(false);
            } else {
                globalStatus.setText("📥 " + completedCount + "/3 مكتمل");
            }
        });
    }
    
    @FXML
    private void handleReset() {
        if (task1 != null) task1.stopDownload();
        if (task2 != null) task2.stopDownload();
        if (task3 != null) task3.stopDownload();
        
        try {
            if (task1 != null && task1.isAlive()) task1.join(500);
            if (task2 != null && task2.isAlive()) task2.join(500);
            if (task3 != null && task3.isAlive()) task3.join(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        resetUI();
        
        startButton.setDisable(false);
        resetButton.setDisable(true);
    }
    
    private void resetUI() {
        progressBar1.setProgress(0.0);
        progressBar2.setProgress(0.0);
        progressBar3.setProgress(0.0);
        globalProgress.setProgress(0.0);
        
        file1Percent.setText("0%");
        file2Percent.setText("0%");
        file3Percent.setText("0%");
        
        file1Status.setText("جاهز للتحميل");
        file2Status.setText("جاهز للتحميل");
        file3Status.setText("جاهز للتحميل");
        
        file1Status.setStyle("-fx-text-fill: #aaa;");
        file2Status.setStyle("-fx-text-fill: #aaa;");
        file3Status.setStyle("-fx-text-fill: #aaa;");
        
        globalStatus.setText("اضغط 'بدء التحميل' لتحميل الملفات");
        
        completedCount = 0;
        task1 = null;
        task2 = null;
        task3 = null;
    }
}
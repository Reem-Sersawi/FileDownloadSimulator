package application;

import javafx.application.Platform;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;

public class DownloadTask extends Thread {
    
    private final int fileId;
    private final ProgressBar progressBar;
    private final Label statusLabel;
    private final Label percentLabel;
    private final Runnable onComplete;
    
    private volatile boolean running = true;
    private volatile double progress = 0.0;
    
    public DownloadTask(int fileId, ProgressBar progressBar, Label statusLabel, 
                        Label percentLabel, Runnable onComplete) {
        this.fileId = fileId;
        this.progressBar = progressBar;
        this.statusLabel = statusLabel;
        this.percentLabel = percentLabel;
        this.onComplete = onComplete;
    }
    
    @Override
    public void run() {
        Platform.runLater(() -> {
            statusLabel.setText("جاري التحميل...");
            statusLabel.setStyle("-fx-text-fill: #ffd700;");
        });
        
        while (running && progress < 1.0) {
            try {
                int delay = 50 + (int)(Math.random() * 150);
                Thread.sleep(delay);
                
                double increment = 0.005 + (Math.random() * 0.025);
                progress = Math.min(1.0, progress + increment);
                
                // ← التعديل الأول: إيقاف الـ loop فوراً عند الوصول 100%
                if (progress >= 1.0) {
                    running = false;
                }
                
                final double currentProgress = progress;
                Platform.runLater(() -> {
                    progressBar.setProgress(currentProgress);
                    int percent = (int)(currentProgress * 100);
                    percentLabel.setText(percent + "%");
                    
                    if (currentProgress >= 1.0) {
                        statusLabel.setText("✅ اكتمل التحميل!");
                        statusLabel.setStyle("-fx-text-fill: #00ff88;");
                        if (onComplete != null) {
                            onComplete.run();
                        }
                    }
                });
                
            } catch (InterruptedException e) {
                break;
            }
        }
        
        if (!running && progress < 1.0) {
            Platform.runLater(() -> {
                statusLabel.setText("⏹️ تم الإيقاف");
                statusLabel.setStyle("-fx-text-fill: #ff6b6b;");
            });
        }
    }
    
    public void stopDownload() {
        running = false;
        this.interrupt();
    }
    
    public boolean isComplete() {
        return progress >= 1.0;
    }
    
    public double getProgress() {
        return progress;
    }
}
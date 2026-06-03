package threads.controller; 

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ProgressBar;
import java.util.Random;

public class DownloadFilesController {

    @FXML 
    private ProgressBar pb1;
    @FXML 
    private ProgressBar pb2;
    @FXML 
    private ProgressBar pb3;

    @FXML 
    private Button btnStart;

    @FXML
    public void handleDownload(ActionEvent event) {
        btnStart.setDisable(true);
        
       
        startDownloadThread(pb1);
        startDownloadThread(pb2);
        startDownloadThread(pb3);
    }

    private void startDownloadThread(ProgressBar pb) {
        Thread thread = new Thread(() -> {
            Random random = new Random();
            double progress = 0.0;

            while (progress <= 1.0) {
                final double currentProgress = progress;
                
        
                Platform.runLater(() -> pb.setProgress(currentProgress));

                try {
                   
                    Thread.sleep(100 + random.nextInt(200));
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                
                progress += 0.05; 
            }
        });
        
        thread.setDaemon(true); 
        thread.start();
    }
}
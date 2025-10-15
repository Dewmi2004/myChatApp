package lk.ijse.mychatapp;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.net.Socket;
import java.net.URL;
import java.nio.file.Files;
import java.util.ResourceBundle;

public class Client implements Initializable {

    @FXML
    private ImageView imageView;

    @FXML
    private TextArea txtArea;

    @FXML
    private TextField txtMessage;
Socket socket;

    @FXML
    void sendImageOnAction(ActionEvent event) throws IOException {
        FileChooser fc = new FileChooser();
        File f = fc.showOpenDialog(new Stage());
        if(f!=null){
            byte[] image = Files.readAllBytes(f.toPath());
            DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
            dos.writeUTF("IMAGE");
            dos.writeInt(image.length);
            dos.write(image);
            dos.flush();
            txtArea.appendText(f.getName()+"\n");
            txtArea.appendText(f.getAbsolutePath()+"\n");
            txtArea.appendText("Image has been sent");
        }
    }

    @FXML
    void sendOnAction(ActionEvent event) throws IOException {
        DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
        dos.writeUTF(txtMessage.getText());
        dos.flush();

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
       Thread thread = new Thread(() -> {
        try {
            socket = new Socket("localhost",3000);
            DataInputStream dis = new DataInputStream(socket.getInputStream());
            while(true){
                String message = dis.readUTF();
                txtArea.appendText(message + "\n");

            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
       });
       thread.start();
    }
}

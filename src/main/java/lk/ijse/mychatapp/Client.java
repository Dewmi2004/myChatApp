package lk.ijse.mychatapp;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.net.URL;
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
    void sendImageOnAction(ActionEvent event) {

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

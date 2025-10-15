package lk.ijse.mychatapp;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.URL;
import java.util.ResourceBundle;

public class Server implements Initializable {

    @FXML
    private ImageView imageView;

    @FXML
    private TextArea txtArea;

    @FXML
    private TextField txtMessage;

    ServerSocket serverSocket;
    Socket socket;
    @FXML
    void sendOnAction(ActionEvent event) throws IOException {
        DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
        dos.writeUTF(txtMessage.getText());
        dos.flush();


    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Thread t1 =new Thread(()->{
        try {
             serverSocket = new ServerSocket(3000);
            txtArea.appendText("Server started\n");
             socket = serverSocket.accept();
            txtArea.appendText("Client connected\n");
            DataInputStream dataInputStream = new DataInputStream(socket.getInputStream());
            while(true){
                String message = dataInputStream.readUTF();
                if(message.equals("IMAGE")){
                    int length=dataInputStream.readInt();
                    byte[] imageBytes=new byte[length];
                    dataInputStream.readFully(imageBytes);
                    ByteArrayInputStream bais = new ByteArrayInputStream(imageBytes);
                    Image image=new Image(bais);
                    imageView.setImage(image);
                }
                txtArea.appendText(message + "\n");

            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        });
        t1.start();
    }
}

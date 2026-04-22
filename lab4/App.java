package lab4;

import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
      
      Button btn = new Button("submitted ");
      VBox vbox = new VBox();
     
      TextField txt = new TextField();
      Label lb1 = new Label("see text here");


      vbox.getChildren().addAll(txt, btn, lb1);
      btn.setOnAction(e -> {
        System.out.println("Submitted: "+ txt.getText());
        lb1.setText(txt.getText());
      });




//       Button submitBtn = new Button("Submit");
// submitBtn.setOnAction(e -> {
//     System.out.println("Submitted: "+ textField.getText());
// });




//       btn.setOnMouseClicked(e -> {
//     System.out.println("Mouse Clicked at: " + e.getSceneX()+ ", "+ e.getSceneY());

//       });
      
//       btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: pink;")) ;
//       btn.setOnMouseExited(e -> btn.setStyle ("") );

//       vbox.getChildren().add(btn);


Scene scene = new Scene(vbox, 400, 300);
scene.setOnKeyPressed(e -> {
    if (e.getCode() == KeyCode.ENTER){
        System.out.println("Enter key pressed!");
    }
});

scene.setOnKeyReleased(new EventHandler<KeyEvent>() {
    @Override
    public void handle(KeyEvent e){
        System.out.println("key released: "+ e.getCode());
        lb1.setText(e.getCode().toString());
    }
});


// scene.setOnKeyReleased(e ->{
//     System.out.println("key released: "+ e.getCode());
// } );

      

//         //scene = new Scene(loadFXML("primary"), 640, 480);
        stage.setScene(scene);
        stage.show();
   }





    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }

}

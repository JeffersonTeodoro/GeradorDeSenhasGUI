import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.geometry.Insets;
import java.security.SecureRandom;


public class GeradorDeSenhasGUI extends Application {

    @Override
    public void start(Stage palco) {

        palco.setTitle("Gerador de Senhas");

        Label labelTamanhoSenha = new Label("Tamanho da senha:");
        labelTamanhoSenha.setStyle(" -fx-font-family: 'Constantia'; -fx-text-fill: white; -fx-background-color: black;");
        TextField campoTamanhoSenha = new TextField();
        campoTamanhoSenha.setText("4");  // Sugestão de tamanho de senha
        campoTamanhoSenha.setStyle("-fx-text-fill: cyan; -fx-background-color: black;");

        Label labelSenhaGerada = new Label("Senha gerada:");
        labelSenhaGerada.setStyle("-fx-font-family: 'Constantia'; -fx-text-fill: white; -fx-background-color: black;");
        TextField campoSenhaGerada = new TextField();
        campoSenhaGerada.setEditable(false);
        campoSenhaGerada.setStyle("-fx-text-fill: cyan; -fx-background-color: black;");

        Button botaoGerar = new Button("Gerar Senha");
        botaoGerar.setStyle("-fx-font-family: 'Constantia'; -fx-text-fill: white; -fx-background-color: black;");
        botaoGerar.setOnAction(e -> {
            int tamanhoSenha = Integer.parseInt(campoTamanhoSenha.getText()); // Pego o tamanho desejado
            String senha = GeradorDeSenhasGUI.gerarSenha(tamanhoSenha); // Gero a senha
            campoSenhaGerada.setText(senha); // Mostro a senha gerada para o usuário
        });

        VBox vBox = new VBox(labelTamanhoSenha, campoTamanhoSenha, botaoGerar, labelSenhaGerada, campoSenhaGerada);
        vBox.setSpacing(10); // Configura espaçamento entre os componentes
        vBox.setPadding(new Insets(10)); // Adiciona um espaçamento de 10 pixels em todas as bordas

        Scene cena = new Scene(vBox, 300, 200);
        palco.setScene(cena);
        palco.show();
    }

    // ✅
    public static String gerarSenha(int comprimento) {
        String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()-_=+[]{}|;:,.<>?/";
        SecureRandom random = new SecureRandom();
        StringBuilder senha = new StringBuilder();

        for (int i = 0; i < comprimento; i++) {
            int index = random.nextInt(caracteres.length());
            senha.append(caracteres.charAt(index));
        }
        return senha.toString();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

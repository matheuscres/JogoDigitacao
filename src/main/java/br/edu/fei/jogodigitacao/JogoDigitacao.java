package br.edu.fei.jogodigitacao;

import br.edu.fei.view.TelaDigitacao;

public class JogoDigitacao {

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            TelaDigitacao telaPrincipal = new TelaDigitacao();
            telaPrincipal.setVisible(true);
        });
    }
}

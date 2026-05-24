package br.edu.fei.controller;

import br.edu.fei.model.Jogo;
import java.awt.Color;
import java.io.IOException;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;

public class Controller {

    private static final String CAMINHO_SCORE = "src/score.txt";

    private final Jogo jogo;
    private final JLabel labelFrase;
    private final JTextArea areaTextoDigitado;
    private final JFrame janelaJogo;

    public Controller(JLabel labelFrase, JTextArea areaTextoDigitado, JFrame janelaJogo) {
        this.labelFrase = labelFrase;
        this.areaTextoDigitado = areaTextoDigitado;
        this.janelaJogo = janelaJogo;
        this.jogo = new Jogo();

        iniciarJogo();
    }

    private void iniciarJogo() {
        try {
            jogo.carregarFrases("src/frases.txt");

            if (jogo.getTotalFrases() == 0) {
                JOptionPane.showMessageDialog(janelaJogo, "Nenhuma frase encontrada no arquivo.");
                janelaJogo.dispose();
                return;
            }

            mostrarFraseAtual();
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(janelaJogo, "Erro ao carregar frases.txt");
            janelaJogo.dispose();
        }
    }

    private void mostrarFraseAtual() {
        labelFrase.setText("<html><body style='width: 350px'>" + jogo.getTextoFraseAtual() + "</body></html>");
        areaTextoDigitado.setText("");
        areaTextoDigitado.setForeground(Color.BLACK);
        areaTextoDigitado.requestFocusInWindow();
    }

    public void confirmarFrase() {
        if (jogo.terminou()) {
            return;
        }

        String textoDigitado = areaTextoDigitado.getText();
        boolean respostaCerta = jogo.verificarFrase(textoDigitado);

        JOptionPane.showMessageDialog(
                janelaJogo,
                respostaCerta ? "Frase correta!" : "Frase errada!"
        );

        if (jogo.terminou()) {
            finalizarJogo();
        } else {
            mostrarFraseAtual();
        }
    }

    public boolean fraseAtualCorreta() {
        if (jogo.terminou()) {
            return false;
        }
        return jogo.compararFraseAtual(areaTextoDigitado.getText());
    }

    public void aplicarCorDoTextoNoHover() {
        areaTextoDigitado.setForeground(fraseAtualCorreta() ? Color.GREEN.darker() : Color.RED);
    }

    public void restaurarCorDoTexto() {
        areaTextoDigitado.setForeground(Color.BLACK);
    }

    private void finalizarJogo() {
        jogo.salvarScoreMaximo(CAMINHO_SCORE);

        int scoreJogador = jogo.getScore();
        int scoreMaximo = jogo.carregarScoreMaximo(CAMINHO_SCORE);

        JOptionPane.showMessageDialog(
                janelaJogo,
                "Fim do jogo!\n\n" +
                "Seu score: " + scoreJogador + "\n" +
                "Score máximo: " + scoreMaximo
        );

        janelaJogo.dispose();
    }
}

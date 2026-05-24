package br.edu.fei.model;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class Jogo {

    private final ArrayList<Frase> listaFrases;
    private int indiceDaFraseAtual;
    private int pontuacao;

    public Jogo() {
        listaFrases = new ArrayList<>();
        indiceDaFraseAtual = 0;
        pontuacao = 0;
    }

    public void carregarFrases(String caminhoDoArquivo) throws IOException {
        listaFrases.clear();
        indiceDaFraseAtual = 0;
        pontuacao = 0;

        try (BufferedReader leitor = abrirLeitorFrases(caminhoDoArquivo)) {
            String linhaLida;
            while ((linhaLida = leitor.readLine()) != null) {
                String frase = linhaLida.trim();
                if (!frase.isEmpty()) {
                    listaFrases.add(new Frase(frase));
                }
            }
        }
    }

    private BufferedReader abrirLeitorFrases(String caminhoDoArquivo) throws IOException {
        return new BufferedReader(new FileReader(caminhoDoArquivo));
    }

    public Frase getFraseAtual() {
        if (indiceDaFraseAtual < listaFrases.size()) {
            return listaFrases.get(indiceDaFraseAtual);
        }
        return null;
    }

    public String getTextoFraseAtual() {
        Frase fraseAtual = getFraseAtual();
        return fraseAtual != null ? fraseAtual.getTexto() : "";
    }

    public boolean compararFraseAtual(String textoDigitado) {
        Frase fraseDaVez = getFraseAtual();
        return fraseDaVez != null && fraseDaVez.comparar(textoDigitado);
    }

    public boolean verificarFrase(String textoDigitado) {
        Frase fraseDaVez = getFraseAtual();

        if (fraseDaVez == null) {
            return false;
        }

        boolean respostaCerta = fraseDaVez.comparar(textoDigitado);
        if (respostaCerta) {
            pontuacao++;
        }

        indiceDaFraseAtual++;
        return respostaCerta;
    }

    public boolean terminou() {
        return indiceDaFraseAtual >= listaFrases.size();
    }

    public int getScore() {
        return pontuacao;
    }

    public int getTotalFrases() {
        return listaFrases.size();
    }

    public int carregarScoreMaximo(String caminhoDoArquivo) {
        Path caminho = Path.of(caminhoDoArquivo);

        if (!Files.exists(caminho)) {
            return 0;
        }

        try (BufferedReader leitor = Files.newBufferedReader(caminho, StandardCharsets.UTF_8)) {
            String linha = leitor.readLine();
            if (linha != null && !linha.isBlank()) {
                return Integer.parseInt(linha.trim());
            }
        } catch (Exception e) {
            return 0;
        }

        return 0;
    }

    public void salvarScoreMaximo(String caminhoDoArquivo) {
        int pontuacaoMaxima = carregarScoreMaximo(caminhoDoArquivo);

        if (pontuacao > pontuacaoMaxima) {
            try (BufferedWriter escritor = Files.newBufferedWriter(Path.of(caminhoDoArquivo), StandardCharsets.UTF_8)) {
                escritor.write(String.valueOf(pontuacao));
            } catch (IOException e) {
                System.out.println("Erro ao salvar score máximo.");
            }
        }
    }
}
















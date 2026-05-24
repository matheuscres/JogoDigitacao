package br.edu.fei.model;

public class Frase {

    private final String textoFrase;

    public Frase(String textoFrase) {
        this.textoFrase = textoFrase;
    }

    public String getTexto() {
        return textoFrase;
    }

    public boolean comparar(String textoDigitado) {
        return textoFrase.trim().equals(textoDigitado.trim());
    }
}

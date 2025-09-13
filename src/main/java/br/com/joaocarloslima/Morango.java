package br.com.joaocarloslima;

public class Morango {
    private int tamanho;
    private int tempoDeVida;
    private int tempoDeCrescimento;

    public Morango (int tempoDeCrescimento) {
        this.tamanho = 1;
        this.tempoDeVida = 5;
        this.tempoDeCrescimento = tempoDeCrescimento;
    }

    public void crescer() {

        tempoDeVida++;

        if (tempoDeVida % tempoDeCrescimento == 0 && tamanho < 4) {
            tamanho++;
        }
    }

    public boolean podeColher() {
        return tamanho == 4;
    }

    public String getImagem() {
        return "imagens/batata" + tamanho + ".png";

    }

    public int getTamanho() {
        return tamanho;
    }

    public int getTempoDeVida() {
        return tempoDeVida;
    }
}
package br.com.joaocarloslima;

public class Celeiro {
    private int capacidade; 
    private int qtdeBatatas;
    private int qtdeCenouras;
    private int qtdeMorangos;

    //Construtor
    public Celeiro(int capacidade) {
        this.capacidade = capacidade;
        this.qtdeBatatas = 0;
        this.qtdeCenouras = 0;
        this.qtdeMorangos = 0;
    }
   
    //Armazenamento com duas unidades conforme slide
    public void armazenarBatatas() throws Exception {
        if (getEspacoDisponivel() < 2) {
            throw new Exception("Celeiro Lotado! Não cabe mais batatas.");
        }
        qtdeBatatas += 2;
    }

    public void armazenarCenouras() throws Exception {
        if (getEspacoDisponivel() < 2) {
            throw new Exception("Celeiro Lotado! Não cabe mais cenouras.");
        }
        qtdeCenouras += 2;
    }

    public void armazenarMorangos() throws Exception {
        if (getEspacoDisponivel() < 2) {
            throw new Exception("Celeiro Lotado! Não cabe mais morangos.");
        }
        qtdeMorangos += 2;
    }

    //Consumo - conforme o slide
    public void consumirBatata() throws Exception {
        if (qtdeBatatas <= 0) {
            throw new Exception("Não tem Batatas para consumir!");
        }
        qtdeBatatas--;
    }

    public void consumirCenoura() throws Exception {
        if (qtdeCenouras <= 0) {
            throw new Exception("Não tem Cenouras para consumir!");
        }
        qtdeCenouras--;
    }

    public void consumirMorango() throws Exception {
        if (qtdeMorangos <= 0) {
            throw new Exception("Não tem Morangos para consumir!");
        }
        qtdeMorangos--;
    }

    //Espaço disponível e ocupação
    public int getEspacoDisponivel() {
        return capacidade - getOcupacao();
    }

    public int getOcupacao() {
        return qtdeBatatas + qtdeCenouras + qtdeMorangos;
    }

    public boolean celeiroCheio() {
        return getOcupacao() >= capacidade;
    }

    //Gets
    public int getQtdeBatatas() {
        return qtdeBatatas;
    }

    public int getQtdeCenouras() {
        return qtdeCenouras;
    }

    public int getQtdeMorangos() {
        return qtdeMorangos;
    }

    public int getCapacidade() {
        return capacidade;
    }

    //Sets
    public void setCapacidade(int capacidade) {
        this.capacidade = capacidade;
    }

    public void setQtdeBatatas(int qtdeBatatas) {
        this.qtdeBatatas = qtdeBatatas;
    }

    public void setQtdeCenouras(int qtdeCenouras) {
        this.qtdeCenouras = qtdeCenouras;
    }

    public void setQtdeMorangos(int qtdeMorangos) {
        this.qtdeMorangos = qtdeMorangos;
    }
}

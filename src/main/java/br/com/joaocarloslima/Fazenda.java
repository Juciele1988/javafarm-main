package br.com.joaocarloslima;

import java.util.ArrayList;
import java.util.List;

public class Fazenda {
    private List<Terreno> terrenos;
    private Celeiro celeiro;

    //CRIANDO A FAZENDA NA DIMENSAO
    public Fazenda(int capacidadeCeleiro) {
        terrenos = new ArrayList<>();

        for (int i = 0; i < 13; i++) {
            for (int j = 0; j < 13; j++) {
                terrenos.add(new Terreno(i, j));
            }
        }
        celeiro = new Celeiro(capacidadeCeleiro);
    }

    //PLANTAÇÃO  

    public void plantarBatata(int x, int y) throws Exception {
        Terreno terreno = getTerreno(x, y);

        if (terreno.estaOcupado()) {
            throw new Exception("Terreno (" + x + "," + y + ") já está ocupado.");
        }

        if (celeiro.getQtdeBatatas() <= 0) {
            throw new Exception("Não há Batatas no celeiro para plantar.");
        }

        terreno.plantar(new Batata(3));
        celeiro.consumirBatata();
    }

    public void plantarCenoura(int x, int y) throws Exception {
        Terreno terreno = getTerreno(x, y);

        if (terreno.estaOcupado()) {
            throw new Exception("Terreno (" + x + "," + y + ") já está ocupado.");
        }

        if (celeiro.getQtdeCenouras() <= 0) {
            throw new Exception("Não há Cenouras no celeiro para plantar.");
        }

        terreno.plantar(new Cenoura(2));
        celeiro.consumirCenoura();
    }

    public void plantarMorango(int x, int y) throws Exception {
        Terreno terreno = getTerreno(x, y);

        if (terreno.estaOcupado()) {
            throw new Exception("Terreno (" + x + "," + y + ") já está ocupado.");
        }

        if (celeiro.getQtdeMorangos() <= 0) {
            throw new Exception("Não há Morangos no celeiro para plantar.");
        }

        terreno.plantar(new Morango(4));
        celeiro.consumirMorango();
    }

    public void colher(int x, int y) throws Exception {
        Terreno terreno = getTerreno(x, y);
        terreno.colher(celeiro);
    }

    public Terreno getTerreno(int x, int y) throws Exception {
        return terrenos.stream()
                .filter(t -> t.getX() == x && t.getY() == y)
                .findFirst()
                .orElseThrow(() -> new Exception("Terreno (" + x + "," + y + ") não existe."));
    }

    public Celeiro getCeleiro() {
        return celeiro;
    }
}

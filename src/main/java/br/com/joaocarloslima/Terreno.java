package br.com.joaocarloslima;

public class Terreno {
    private Batata batata;
    private Cenoura cenoura;
    private Morango morango;
    private int x, y;

    //Declarei Terreno  com x e y

    public Terreno(int x, int y) {
        this.x = x;
        this.y = y;
    }

    //Plantar os legumes
    
    public void plantar(Batata b) {
        if (!estaOcupado()) {
            this.batata = b;
        }
    }

   
    public void plantar(Cenoura c) {
        if (!estaOcupado()) {
            this.cenoura = c;
        }
    }

    
    public void plantar(Morango m) {
        if (!estaOcupado()) {
            this.morango = m;
        }
    }

//Colher os legumes

    public void colher(Celeiro celeiro) throws Exception {
    if (batata != null && batata.podeColher()) {
        celeiro.armazenarBatata();
        batata = null; 
    } else if (cenoura != null && cenoura.podeColher()) {
        celeiro.armazenarCenoura();
        cenoura = null;
    } else if (morango != null && morango.podeColher()) {
        celeiro.armazenarMorango();
        morango = null;
    }
}


// Metodo Ocupado  - Boolean  Falso ou verdadeiro


    public boolean estaOcupado() {
        return batata != null || cenoura != null || morango != null;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public Batata getBatata() {
        return batata;
    }

    public Cenoura getCenoura() {
        return cenoura;
    }

    public Morango getMorango() {
        return morango;
    }
}

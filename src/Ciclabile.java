public class Ciclabile {
    private int indiceCorrente = 0;
    private int[] elencoElementi;

    public int getElementoSuccessivo() {
        int elemento = elencoElementi[indiceCorrente];
        indiceCorrente++;
        return elemento;
    }

    public boolean hasAncoraElementi() {
        if (elencoElementi.length == 0) {
            return false;
        }
        return indiceCorrente < this.elencoElementi.length;
    }

    public Ciclabile(int[] elenco) {
        this.elencoElementi = elenco;
        if (this.elencoElementi.length > 0) {
            indiceCorrente = 0;
        }
    }

    public Ciclabile() {
        this.elencoElementi = new int[0];

    }

    public void addElemento(int elementoDaAggiungere) {
        int[] nuovoElenco = new int[this.elencoElementi.length + 1];

        for (int i = 0; i < this.elencoElementi.length; i++) {
            nuovoElenco[i] = this.elencoElementi[i];
        }

        nuovoElenco[this.elencoElementi.length] = elementoDaAggiungere;
        this.elencoElementi = nuovoElenco;
    }
}

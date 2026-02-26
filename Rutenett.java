
class Rutenett {
    int antRader;
    int antKolonner;
    Celle[][] rutene;

    public Rutenett(int rader, int kolonner){
        antRader = rader;
        antKolonner = kolonner;
        rutene = new Celle[antRader][antKolonner];
    }

    // For at spillet skal fungere som tenkt, må noen celler være levende fra start.
    // Ved å bruke .random() har hver celle en 33% sjanse for det.
    private void lagCelle(int rad, int kol){
        Celle celle = new Celle();
        double tall = Math.random();
        if (tall <= 0.333){
            celle.settLevende();
        }
        rutene[rad][kol] = celle;
    }

    public void fyllMedTilfeldigeCeller(){
        for (int r = 0; r < rutene.length; r++){
            for (int k = 0; k < rutene[r].length; k++){
                this.lagCelle(r, k);
            }
        }
    }

    public Celle hentCelle(int rad, int kol){
        if ((rad > antRader-1) || (rad < 0)){
            return null;
        } else if ((kol > antKolonner-1) || (kol < 0)){
            return null;
        }
        return rutene[rad][kol];
    }

    public void tegnRutenett(){
        String linje= "";

        for(int i = 0; i < antKolonner; i++){ 
            linje += "+---";
        }

        linje += "+"; 
        System.out.println();

        System.out.print(linje + "\n"); 

        for (int r = 0; r < antRader; r++){
            for (int k = 0; k < antKolonner; k++){
                Celle c = this.hentCelle(r,k);
                String row = ("| " + c.hentStatusTegn() + " ");
                System.out.print(row);
                }
            System.out.print("| \n");

            System.out.print(linje + "\n"); 
            }
    }

    public void settNaboer(int rad, int kol){
        Celle celle1 = this.hentCelle(rad, kol);

        // Alle naboene for en gitt celle vil være innenfor range -1 til +1 fra den gitte cellens rad og kolonne.
        // Her itereres det gjennom disse posisjonene, og henter ut cellene på de mulige nabo-posisjonene.
        for (int r = rad-1 ; r <= rad + 1 ; r++){
            for(int k = kol-1 ; k <= kol + 1 ; k++){
                Celle celle2 = this.hentCelle(r,k);
                if ((celle2 != null) && (celle2 != celle1)){ 
                    celle1.leggTilNabo(celle2);
                }
            }
        }
    }

    public void kobleAlleCeller(){
        for (int r = 0; r <= antRader -1; r++){
            for(int k = 0; k <= antKolonner -1; k++){
                this.settNaboer(r,k);
            }
        }
    }

    public int antallLevende(){
        int teller = 0;

        for (int r = 0; r <= antRader -1; r++){
            for(int k = 0; k <= antKolonner -1; k++){
                Celle c = this.hentCelle(r, k);
                if ((c != null) && (c.erLevende())){
                    teller ++;
                }
            }
        }
        return teller;
    }
}
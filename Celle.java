class Celle{
    boolean levende;
    int antNaboer;
    int antLevendeNaboer;
    Celle[] naboer;

    public Celle(){
        levende = false;
        antNaboer = 0;
        antLevendeNaboer = 0;
        naboer = new Celle[8];
        
    }

    public void settDød(){
        levende = false;
    }

    public void settLevende(){
        levende = true;
    }

    public boolean erLevende(){
        return levende;
    }

    public char hentStatusTegn(){
        char tegn = '.'; 

        if (levende){
            tegn = 'O';
        }
        return tegn;
    }

    public void leggTilNabo(Celle nabo){
        naboer[antNaboer] = nabo;
        antNaboer ++;
    }

    public void tellLevendeNaboer(){
        antLevendeNaboer = 0;
        for (Celle i : naboer){
            if ((i != null) && (i.erLevende())){ 
                antLevendeNaboer++;
            }
        }
    }

    public void oppdaterStatus(){
        this.tellLevendeNaboer();
        if (levende == true){
            if ((antLevendeNaboer < 2) || (antLevendeNaboer > 3)){
                levende = false;
            }
        } else if (levende == false){
            if (antLevendeNaboer == 3){
                levende = true;
            }
        }
    }

}

class Verden {
    Rutenett rutenett;
    int genNr = 0;

    public Verden(int rad, int kol) {
        rutenett = new Rutenett(rad, kol);
        rutenett.fyllMedTilfeldigeCeller();
        rutenett.kobleAlleCeller();
    }

    public void tegn() {
        // for-loopen printer et gitt antall blanke linjer (her 32),
        // slik at terminalvinduet tømmes for annen tekst når rutenettet tegnes.
        for (int i = 0; i < 32; i++){ 
            System.out.println();
        }
        System.out.println("Generasjonsnummer: " + genNr);
        rutenett.tegnRutenett();
        System.out.println("Det er " + rutenett.antallLevende() + " levende celler.");
        System.out.println();
    }

    public void oppdatering(){
        for (int r = 0; r <= rutenett.antRader -1; r++){
            for (int k = 0; k <= rutenett.antKolonner -1; k++){
                Celle c = rutenett.hentCelle(r,k);
                c.oppdaterStatus();
            }
        } 
        genNr ++; 
    }
}

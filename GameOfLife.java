import java.util.Scanner;

class GameOfLife{
    public static void main(String[] args){
        Scanner tast = new Scanner(System.in); 

        // Programmet lar bruker velge hvor stort rutenettet skal være,
        // ved å ta imot antall for rader og kolonner.
        System.out.println("\nSkriv inn antall rader: ");
        int rad = tast.nextInt();

        System.out.println("\nSkriv inn antall kolonner: ");
        int kol = tast.nextInt();

        Verden verden = new Verden(rad,kol);

        // kaller nextLine på scanner-objektet, slik at den leser til neste linjeskift.
        // Hvis ikke vil while-loopens condition være 'true' to ganger ved første kjøring, 
        // og generasjon 0 og 1 skrives ut samtidig.
        tast.nextLine(); 

        String inp = "";

        // While-loopen vil fortsette så lenge Stringen 'inp' sin lengde er 0.
        // Da kan brukeren trykke enter for å fortsette.
        while (inp.length() == 0){
            verden.tegn();
            verden.oppdatering();
            System.out.println("Trykk enter for å fortsette, eller skriv inn et tegn for avslutte.");
            inp = tast.nextLine();
        }

        tast.close();
    }
}

import java.io.Console;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class RideTheBus {
    static Karte r1Karte;
    static Karte r2Karte;
    static Karte r3Karte;
    static Karte r4Karte;
    static ArrayList<Karte> deck;
    static Scanner scanner = new Scanner(System.in);
    static Random rand = new Random();
    static double einsatz;

    public static void main(String[] args) {
        System.out.print("Einsatz?: ");
        einsatz = scanner.nextDouble();
        System.out.println("Einsatz liegt bei: " + einsatz);
        deck = initDeck();
        round1(deck);
    }

    public static void initGame() {
        deck.clear();
        deck = initDeck();
    }

    public static ArrayList<Karte> initDeck() {
        ArrayList<Karte> deck = new ArrayList<>();
        for (int i = 1; i <= 13; i++) {
            deck.add(new Karte("Pik", i));
        }
        for (int i = 1; i <= 13; i++) {
            deck.add(new Karte("Kreuz", i));
        }
        for (int i = 1; i <= 13; i++) {
            deck.add(new Karte("Karo", i));
        }
        for (int i = 1; i <= 13; i++) {
            deck.add(new Karte("Herz", i));
        }
        return deck;
    }

    public static void round1(ArrayList<Karte> deck) {
        System.out.println("---------------RUNDE 1----------------");
        int randomInt = rand.nextInt(deck.size());
        r1Karte = new Karte(deck.get(randomInt).getMotiv(), deck.get(randomInt).getWert());
        System.out.println("Bonus liegt bei 2x");
        System.out.println("Rot(1) oder Schwarz(2)?");
        int inputUser = scanner.nextInt();

        switch (inputUser) {
            case 1:
                if (deck.get(randomInt).getMotiv() == "Karo" || deck.get(randomInt).getMotiv() == "Herz") {
                    System.out.println("Richtig! Es war Rot!");
                    einsatz = einsatz * 2;
                    System.out.println("Einsatz gerade bei: " + einsatz);
                } else {
                    System.out.println("Falsch! Es war Schwarz!");
                    System.out.println(
                            "Gezogene Karte: " + deck.get(randomInt).getMotiv() + ", " + deck.get(randomInt).getWert());
                    initGame();
                }
                break;
            case 2:
                if (deck.get(randomInt).getMotiv() == "Pik" || deck.get(randomInt).getMotiv() == "Kreuz") {
                    System.out.println("Richtig! Es war Schwarz!");
                    einsatz = einsatz * 2;
                    System.out.println("Einsatz gerade bei: " + einsatz);
                } else {
                    System.out.println("Falsch! Es war Rot!");
                    System.out.println(
                            "Gezogene Karte: " + deck.get(randomInt).getMotiv() + ", " + deck.get(randomInt).getWert());
                    initGame();
                }
                break;
            default:
                System.out.println("Ungültige Eingabe!");
                return;
        }

        deck.remove(randomInt);
        round2(deck);
    }

    public static void round2(ArrayList<Karte> deck) {
        System.out.println("---------------RUNDE 2----------------");
        int randomInt = rand.nextInt(deck.size());
        System.out.println("Bonus liegt bei 4x");
        System.out.println("Vorherige Karte: " + r1Karte.getMotiv() + ", " + r1Karte.getWert());
        System.out.println("Größer(1) oder kleiner(2)?");
        int inputUser = scanner.nextInt();

        switch (inputUser) {
            case 1:
                if (deck.get(randomInt).getWert() > r1Karte.getWert()) {
                    System.out.println("Richtig! Es war größer!");
                    einsatz = einsatz * 4;
                    System.out.println("Einsatz gerade bei: " + einsatz);
                } else {
                    System.out.println("Falsch! Es war kleiner!");
                    System.out.println(
                            "Gezogene Karte: " + deck.get(randomInt).getMotiv() + ", " + deck.get(randomInt).getWert());
                    initGame();
                }
                break;
            case 2:
                if (deck.get(randomInt).getWert() < r1Karte.getWert()) {
                    System.out.println("Richtig! Es war kleiner!");
                    einsatz = einsatz * 4;
                    System.out.println("Einsatz gerade bei: " + einsatz);
                } else {
                    System.out.println("Falsch! Es war größer!");
                    System.out.println(
                            "Gezogene Karte: " + deck.get(randomInt).getMotiv() + ", " + deck.get(randomInt).getWert());
                    initGame();
                }

                break;
            default:
                System.out.println("Ungültige Eingabe!");
                return;
        }
        r2Karte = new Karte(deck.get(randomInt).getMotiv(), deck.get(randomInt).getWert());
        deck.remove(randomInt);
        round3(deck);
    }

    public static void round3(ArrayList<Karte> deck) {
        System.out.println("---------------RUNDE 3----------------");
        int randomInt = rand.nextInt(deck.size());
        System.out.println("Bonus liegt bei 5x");
        System.out.println("Vorherige Karte 1: " + r1Karte.getMotiv() + ", " + r1Karte.getWert());
        System.out.println("Vorherige Karte 2: " + r2Karte.getMotiv() + ", " + r2Karte.getWert());
        System.out.println("Innerhalb(1) oder Ausserhalb(2)?");
        int inputUser = scanner.nextInt();

        int min = Math.min(r1Karte.getWert(), r2Karte.getWert());
        int max = Math.max(r1Karte.getWert(), r2Karte.getWert());
        int wert = deck.get(randomInt).getWert();

        switch (inputUser) {
            case 1:
                if (wert > min && wert < max) {
                    System.out.println("Richtig! Die Karte lag dazwischen.");
                    einsatz = einsatz * 5;
                    System.out.println("Einsatz gerade bei: " + einsatz);
                } else {
                    System.out.println("Falsch! Sie lag nicht dazwischen.");
                    System.out.println(
                            "Gezogene Karte: " + deck.get(randomInt).getMotiv() + ", " + deck.get(randomInt).getWert());
                    initGame();
                }
                break;
            case 2:
                if (wert < min || wert > max) {
                    System.out.println("Richtig! Die Karte lag außerhalb.");
                    einsatz = einsatz * 5;
                    System.out.println("Einsatz gerade bei: " + einsatz);
                } else {
                    System.out.println("Falsch! Sie lag nicht außerhalb.");
                    System.out.println(
                            "Gezogene Karte: " + deck.get(randomInt).getMotiv() + ", " + deck.get(randomInt).getWert());
                    initGame();
                }
                break;
            default:
                System.out.println("Ungültige Eingabe!");
                return;
        }
        r3Karte = new Karte(deck.get(randomInt).getMotiv(), deck.get(randomInt).getWert());
        deck.remove(randomInt);
        round4(deck);
    }

    public static void round4(ArrayList<Karte> deck) {
        System.out.println("---------------RUNDE 4----------------");
        int randomInt = rand.nextInt(deck.size());
        System.out.println("Bonus liegt bei 10x");
        System.out.println("Vorherige Karte 1: " + r1Karte.getMotiv() + ", " + r1Karte.getWert());
        System.out.println("Vorherige Karte 2: " + r2Karte.getMotiv() + ", " + r2Karte.getWert());
        System.out.println("Vorherige Karte 3: " + r3Karte.getMotiv() + ", " + r3Karte.getWert());
        System.out.println("Welche wird die nächste Karte? Pik(1), Kreuz(2), Karo(3) oder Herz(4)");
        int inputUser = scanner.nextInt();

        String farbe = deck.get(randomInt).getMotiv();
        String geraten = "";

        switch (inputUser) {
            case 1:
                geraten = "Pik";
                break;
            case 2:
                geraten = "Kreuz";
                break;
            case 3:
                geraten = "Karo";
                break;
            case 4:
                geraten = "Herz";
                break;
            default:
                System.out.println("Ungültige Eingabe!");
                return;
        }

        System.out.println("Gezogene Karte: " + farbe + ", " + deck.get(randomInt).getWert());

        if (farbe.equals(geraten)) {
            System.out.println("Richtig geraten!");
            einsatz = einsatz * 10;
            System.out.println("Einsatz gerade bei: " + einsatz);
        } else {
            System.out.println("Leider falsch.");
            initGame();
        }

        r4Karte = new Karte(deck.get(randomInt).getMotiv(), deck.get(randomInt).getWert());
        deck.remove(randomInt);
    }
}

class Karte {
    private String motiv;
    private int wert;

    Karte(String motiv, int wert) {
        this.motiv = motiv;
        this.wert = wert;
    }

    public String getMotiv() {

        return motiv;
    }

    public int getWert() {
        return wert;
    }

    public void setMotiv(String motiv) {
        this.motiv = motiv;
    }

    public void setWert(int wert) {
        this.wert = wert;
    }
}
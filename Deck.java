import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Deck {

    public static void main(String[] args) {
        String[] palos = {"Tréboles", "Corazones", "Picas", "Diamantes"};
        String[] colores = {"Negro", "Rojo"};
        String[] valores = {"2","3","4","5","6","7","8","9","10","A","J","Q","K"};

        ArrayList<Card> deck = new ArrayList<>();

        // Crear baraja
        for (String palo : palos) {
            String color = (palo.equals("Tréboles") || palo.equals("Picas")) ? "Negro" : "Rojo";
            for (String valor : valores) {
                deck.add(new Card(palo, color, valor));
            }
        }

        // Probar métodos
        shuffle(deck);
        head(deck);
        pick(deck);
        hand(deck);
    }

    public static void shuffle(ArrayList<Card> deck) {
        Collections.shuffle(deck);
        System.out.println("Se mezcló el Deck.");
    }

    public static void head(ArrayList<Card> deck) {
        Card carta = deck.remove(0);
        System.out.println(carta);
        System.out.println("Quedan " + deck.size() + " cartas en deck");
    }

    public static void pick(ArrayList<Card> deck) {
        Random random = new Random();
        int index = random.nextInt(deck.size());
        Card carta = deck.remove(index);
        System.out.println(carta);
        System.out.println("Quedan " + deck.size() + " cartas en deck");
    }

    public static void hand(ArrayList<Card> deck) {
        if (deck.size() < 5) {
            System.out.println("No hay suficientes cartas.");
            return;
        }
        for (int i = 0; i < 5; i++) {
            Card carta = deck.remove(0);
            System.out.println(carta);
        }
        System.out.println("Quedan " + deck.size() + " cartas en deck");
    }
}




public class Zadanie3_1 {

    public static void main(String[] args) {
        int wysokosc = 5; // Wysokość korony choinki (liczba wierszy)

        // 1. Rysowanie korony choinki (trójkąta z gwiazdek)
        for (int i = 0; i < wysokosc; i++) {
            
            // Rysowanie spacji po lewej stronie, aby wyśrodkować choinkę
            for (int j = 0; j < wysokosc - i - 1; j++) {
                System.out.print(" ");
            }
            
            // Rysowanie gwiazdek (w każdym kolejnym wierszu o 2 więcej: 1, 3, 5, 7, 9)
            for (int k = 0; k < (2 * i + 1); k++) {
                System.out.print("*");
            }
            
            // Przejście do nowej linii po narysowaniu całego wiersza
            System.out.println();
        }

        // 2. Rysowanie pnia choinki na środku (2 wiersze wysokości)
        for (int i = 0; i < 2; i++) {
            // Spacje przesuwające pień dokładnie na środek pod choinką
            for (int j = 0; j < wysokosc - 1; j++) {
                System.out.print(" ");
            }
            System.out.println("#"); // Znak pnia
        }
    }
}
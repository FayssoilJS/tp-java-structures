/**
 * Exercice 1 - Structures alternatives imbriquées
 * Analyse du résultat pour les couples (x=9, y=11) et (x=11, y=9)
*/
class Exercice1 {
    public static void main(String[] args) {

        // Version 1 (sans accolades)
        System.out.println("=== Version 1 ===");
        int x = 9, y = 11;
        System.out.println("x=" + x + ", y=" + y);
        if (x < 10)
            if (y > 10)
                System.out.println("A");
            else
                System.out.println("B");
        System.out.println("C");
 
        x = 11; y = 9;
        System.out.println("x=" + x + ", y=" + y);
        if (x < 10)
            if (y > 10)
                System.out.println("A");
            else
                System.out.println("B");
        System.out.println("C");
 
        // Version 2 (avec accolades)
        System.out.println("\n=== Version 2 ===");
        x = 9; y = 11;
        System.out.println("x=" + x + ", y=" + y);
        if (x < 10) {
            if (y > 10)
                System.out.println("A");
        } else {
            System.out.println("B");
            System.out.println("C");
        }
 
        x = 11; y = 9;
        System.out.println("x=" + x + ", y=" + y);
        if (x < 10) {
            if (y > 10)
                System.out.println("A");
        } else {
            System.out.println("B");
            System.out.println("C");
        }
    }
}
import java.util.Scanner;
import java.util.Random;

public class JeuDevinettes {

    public static void main(String[] args) {

        Scanner saisie = new Scanner(System.in);
        Random aleatoire = new Random();

        // génération du nombre secret entre 1 et 100
        int nombreSecret = aleatoire.nextInt(100) + 1;
        int essaisMax = 10;
        int essais = 0;
        boolean gagne = false;

        System.out.println("=== Bienvenu dans le Jeu de devinettes ===");
        System.out.println("Devine le nombre entre 1 et 100. Tu as 10 essais !");
        System.out.println();

        // boucle principale
        while (essais < essaisMax) {
            essais++;
            System.out.print("Essai " + essais + "/" + essaisMax + " : ");
            int proposition = saisie.nextInt();

            if (proposition == nombreSecret) {
                gagne = true;
                break;
            } else if (proposition < nombreSecret) {
                System.out.println("Trop petit !");
            } else {
                System.out.println("Trop grand !");
            }
        }

        // résultat final
        if (gagne) {
            System.out.println("Bravo ! Tu as trouvé " + nombreSecret + " en " + essais + " essai(s) !");
        } else {
            System.out.println("Perdu ! Le nombre était : " + nombreSecret);
        }

        saisie.close();
    }
}
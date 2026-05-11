import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        // Création du scanner pour lire les entrées utilisateur
        Scanner scanner = new Scanner(System.in);

        // Création du générateur de nombre aléatoire
        Random random = new Random();

        //  Générer un nombre aléatoire entre 1 et 100
        int nombreSecret = random.nextInt(100) + 1;

        // Initialisation des variables
        int essaisRestants = 10;
        int tentative;
        boolean gagne = false;

        // Message de bienvenue
        System.out.println("=== JEU DU NOMBRE À DEVINER ===");
        System.out.println("Un nombre entre 1 et 100 a été choisi.");
        System.out.println("Tu as 10 essais pour le trouver !\n");

        //  Créer une boucle qui demande à l'utilisateur de deviner un nombre
        for (int essai = 1; essai <= 10; essai++) {
            essaisRestants = 11 - essai;
            System.out.println("Essai n°" + essai + " - Il te reste " + essaisRestants + " essai(s)");
            System.out.print("Entre ton nombre : ");

            //  Lire l'entrée de l'utilisateur
            tentative = scanner.nextInt();

            // Comparer avec le nombre aléatoire
            if (tentative == nombreSecret) {
                gagne = true;
                // 5. S'il a deviné, fin de la boucle et message de victoire
                System.out.println("\n FÉLICITATIONS ! ");
                System.out.println("Tu as deviné le nombre " + nombreSecret + " !");
                System.out.println("Tu as gagné !");
                break;
            } else if (tentative > nombreSecret) {
                // Indiquer si le nombre est supérieur
                System.out.println("Indice : " + tentative + " est PLUS GRAND que le nombre secret.\n");
            } else {
                // Indiquer si le nombre est inférieur
                System.out.println("Indice : " + tentative + " est PLUS PETIT que le nombre secret.\n");
            }
        }

        // S'il a utilisé les 10 essais sans gagner
        if (!gagne) {
            System.out.println("\n PERDU ! ");
            System.out.println("Tu as utilisé tous tes 10 essais.");
            System.out.println("Désolé le nombre secret était : " + nombreSecret);
            System.out.println("Tu as perdu !");
        }

        // Fermeture du scanner
        scanner.close();
    }
}

import java.util.Random;
import java.util.Scanner;

public class JeuDeDevinettes {
    private static final int minimum = 1;
    private static final int maximum = 100;
    private static final int nombreEssaie = 10;

    private final Scanner scanner;
    private final Random random;

    public JeuDeDevinettes() {
        this.scanner = new Scanner(System.in);
        this.random = new Random();
    }

    public void demarrer() {
        int nombreSecret = genererNombreSecret();
        int nombreEssaisUtilises = 0;
        boolean nombreTrouve = false;

        afficherIntroduction();

        while (!nombreTrouve) {
            try {
                verifierLimiteEssais(nombreEssaisUtilises);

                int proposition = lireProposition(nombreEssaisUtilises + 1);
                nombreEssaisUtilises++;

                nombreTrouve = comparerProposition(proposition, nombreSecret);
            } catch (IllegalArgumentException exception) {
                System.out.println(exception.getMessage());
                System.out.println("Cette saisie ne compte pas comme un essai.\n");
            } catch (IllegalStateException exception) {
                System.out.println(exception.getMessage());
                System.out.println("Le nombre secret etait : " + nombreSecret);
                break;
            } catch (Exception exception) {
                System.out.println("Une erreur inattendue est survenue : " + exception.getMessage());
                break;
            }
        }
    }

    private int genererNombreSecret() {
        return random.nextInt(maximum - minimum + 1) + minimum;
    }

    private void afficherIntroduction() {
        System.out.println("Bienvenue dans le jeu de devinettes !");
        System.out.println("Devinez le nombre secret entre 1 et 100.");
        System.out.println("Vous avez " + nombreEssaie + " essais.\n");
    }

    private int lireProposition(int essaiActuel) {
        System.out.print("Essai " + essaiActuel + "/" + nombreEssaie + " - Entrez un nombre : ");
        String saisie = scanner.nextLine().trim();

        try {
            int proposition = Integer.parseInt(saisie);
            verifierNombreValide(proposition);
            return proposition;
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Erreur : vous devez entrer un nombre entier.");
        }
    }

    private void verifierNombreValide(int proposition) {
        if (proposition < minimum || proposition > maximum) {
            throw new IllegalArgumentException("Erreur : le nombre doit etre compris entre 1 et 100.");
        }
    }

    private void verifierLimiteEssais(int nombreEssaisUtilises) {
        if (nombreEssaisUtilises >= nombreEssaie) {
            throw new IllegalStateException("Perdu ! Vous avez utilise les 10 essais.");
        }
    }

    private boolean comparerProposition(int proposition, int nombreSecret) {
        if (proposition == nombreSecret) {
            System.out.println("Felicitations ! Vous avez gagne !");
            return true;
        }

        if (proposition > nombreSecret) {
            System.out.println("Nombre propose plus grand.\n");
        } else {
            System.out.println("Nombre propose plus petit.\n");
        }

        return false;
    }
}
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

/**
 * Le programme génère un nombre secret entre 1 et 100.
 * Le joueur dispose de 10 essais pour trouver ce nombre.
 * Après chaque proposition valide, le programme indique si la proposition est
 * plus grande ou plus petite que le nombre secret.
 */
public class JeuDeDevinettes {
    private static final int minimum = 1;
    private static final int maximum = 100;
    private static final int nombreEssaie = 10;

    private final Scanner scanner;
    private final Random random;

    /**
     * Initialise les objets nécessaires au jeu.

     * Le Scanner sert à lire les réponses de l'utilisateur.
     * Le Random sert à générer le nombre secret.
     */
    public JeuDeDevinettes() {
        this.scanner = new Scanner(System.in);
        this.random = new Random();
    }

    /**
     * La méthode gère les essais du joueur, compare chaque proposition au
     * nombre secret et intercepte les erreurs possibles avec des blocs try/catch.
     */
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
            } catch (InputMismatchException exception) {
                // Une erreur de saisie ne doit pas faire perdre un essai au joueur.
                System.out.println(exception.getMessage());
                System.out.println("Cette saisie ne compte pas comme un essai.\n");
            } catch (IllegalStateException exception) {
                // Cette exception signale que le joueur a utilisé tous ses essais.
                System.out.println(exception.getMessage());
                System.out.println("Le nombre secret était : " + nombreSecret);
                break;
            } catch (Exception exception) {
                // Sécurité supplémentaire pour éviter un arrêt brutal du programme.
                System.out.println("Une erreur inattendue est survenue : " + exception.getMessage());
                break;
            }
        }
    }

    /**
     * Génère le nombre secret dans l'intervalle autorisé.
     *
     * @return un nombre entier compris entre minimum et maximum
     */
    private int genererNombreSecret() {
        // Le +1 permet d'inclure la borne maximum dans le tirage.
        return random.nextInt(maximum - minimum + 1) + minimum;
    }

    /**
     * Affiche les consignes au début de la partie.
     */
    private void afficherIntroduction() {
        System.out.println("Bienvenue dans le jeu de devinettes !");
        System.out.println("Devinez le nombre secret entre 1 et 100.");
        System.out.println("Vous avez " + nombreEssaie + " essais.\n");
    }

    /**
     * Demande une proposition au joueur et la transforme en entier.
     *
     * @param essaiActuel numéro de l'essai en cours
     * @return la proposition validée du joueur
     * @throws IllegalArgumentException si la saisie n'est pas un entier valide
     */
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

    /**
     * Vérifie que la proposition du joueur respecte l'intervalle du jeu.
     *
     * @param proposition nombre proposé par le joueur
     * @throws IllegalArgumentException si le nombre est hors de l'intervalle autorisé
     */
    private void verifierNombreValide(int proposition) {
        if (proposition < minimum || proposition > maximum) {
            throw new IllegalArgumentException("Erreur : le nombre doit être compris entre 1 et 100.");
        }
    }

    /**
     * Vérifie si le joueur a encore le droit de jouer.
     *
     * @param nombreEssaisUtilises nombre d'essais déjà utilisés
     * @throws IllegalStateException si le joueur a atteint la limite d'essais
     */
    private void verifierLimiteEssais(int nombreEssaisUtilises) {
        if (nombreEssaisUtilises >= nombreEssaie) {
            throw new IllegalStateException("Perdu ! Vous avez utilisé les 10 essais.");
        }
    }

    /**
     * Compare la proposition du joueur avec le nombre secret.
     *
     * @param proposition nombre proposé par le joueur
     * @param nombreSecret nombre généré par l'ordinateur
     * @return true si le joueur a trouvé le nombre secret, sinon false
     */
    private boolean comparerProposition(int proposition, int nombreSecret) {
        if (proposition == nombreSecret) {
            System.out.println("Félicitations ! Vous avez gagné !");
            return true;
        }

        if (proposition > nombreSecret) {
            System.out.println("Le nombre proposé est plus grand que le nombre secret.\n");
        } else {
            System.out.println("Le nombre proposé est plus petit que le nombre secret.\n");
        }

        return false;
    }
}
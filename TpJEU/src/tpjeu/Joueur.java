/*
 * TP Jeu
 * Alexandre Hannebicque
 * Andrea Lombardi
 * 06/11/26
 *
 */
package tpjeu;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author alexandrehannebicque
 */
public class Joueur {

    String pseudo;     // pseudo du joueur 
    private int[][] grille;     // la grille du jeu en 4x4 pour les joueurs
    private boolean humain;
    private boolean medRouge = false, medVerte = false, medJaune = false, medBleue = false;  //indique si le joueur a déjà gagné une médaille et sa couleur
    private int nbreVides;
    private Scanner sc = new Scanner(System.in);
    private final String ROUGE = "\u001B[31m";
    private final String VERT = "\u001B[32m";
    private final String JAUNE = "\u001B[33m";
    private final String BLEU = "\u001B[34m";
    private final String FIN_COULEUR = "\u001B[0m";     //remet la couleur normale du texte
    private boolean ValCase;

    public Joueur(String pseudo) {     //Constructeur des Joueurs 
        this.pseudo = pseudo;
        this.humain = true;
        grille = new int[4][4];

    }

    public Joueur() {                   //Constructeur de l'ordinateur
        pseudo = "Ordinateur";
        humain = false;
        grille = new int[4][4];
    }

    public void afficher() {            //affichage de la grille 
        System.out.println();
        System.out.println("Grille de " + pseudo + "\n");
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(couleurPion(grille[j][i]) + grille[j][i] + FIN_COULEUR + " ");
            }
            System.out.println();
        }
        System.out.println();

    }

    private String couleurPion(int pion) {              //donne la couleur d'affichage d'un pion
        switch (pion) {
            case 1:
                return ROUGE;
            case 2:
                return VERT;
            case 3:
                return JAUNE;
            case 4:
                return BLEU;
            default:
                return "";
        }
    }

    public int choixCouleur(int[] tabCoul) {        //le joueur choisi le pion et la couleur à garder 
        //Le joueur choisi une couleurs parmis celles piochées 

        int z1, z2;
        z1 = tabCoul[0];
        z2 = tabCoul[1];

        String r = "Rouge", v = "Vert", j = "Jaune", b = "Bleue";
        System.out.print("Voici les couleurs tirées ––––––> ");
        switch (z1) {
            case 1 ->
                System.out.print(r + "(1)");
            case 2 ->
                System.out.print(v + "(2)");
            case 3 ->
                System.out.print(j + "(3)");
            case 4 ->
                System.out.print(b + "(4)");
        }
        System.out.print(" et ");
        switch (z2) {
            case 1 ->
                System.out.print(r + "(1)");
            case 2 ->
                System.out.print(v + "(2)");
            case 3 ->
                System.out.print(j + "(3)");
            case 4 ->
                System.out.print(b + "(4)");
        }

        int choixCoul = -1;
        do {
            System.out.println("\n\n" + pseudo + ", Quel pion choisis-tu ? (pion 1 ou pion 2)");

            String choix = sc.nextLine();

            if (choix.equals("pion 1") || choix.equals("pion1") || choix.equals("Pion 1") || choix.equals("Pion1") || choix.equals("1")) {
                choixCoul = z1;
            } else if (choix.equals("pion 2") || choix.equals("pion2") || choix.equals("Pion2") || choix.equals("Pion 2") || choix.equals("2")) {
                choixCoul = z2;
            } else {
                System.out.print("Erreur, choix invalide");

            }
        } while (choixCoul == -1);

        return (choixCoul);
    }

    private int lireEntier() {              //redemande tant que le joueur n'a pas tapé un nombre
        while (!sc.hasNextInt()) {
            sc.nextLine();
            System.out.println("Erreur, il faut taper un nombre");
        }
        int nombre = sc.nextInt();
        sc.nextLine();
        return nombre;
    }

    public int[] placeCouleur(int choixCoul) {              //le joueur place la couleur choisi dans sa grille 
        int ligne = 1;
        int colonne = 1;
        System.out.println(pseudo + ", quelle case veux-tu choisir ?\n");
        while (true) {
            System.out.println("Quelle ligne : ");
            ligne = lireEntier();
            System.out.println("Et quelle colonne : ");
            colonne = lireEntier();
            if ((ligne > 0 && ligne < 5) && (colonne > 0 && colonne < 5) && (grille[colonne - 1][ligne - 1] == 0)) {
                colonne = colonne - 1;
                ligne = ligne - 1;
                grille[colonne][ligne] = choixCoul;
                break;
            } else {
                System.out.println("Erreur veuillez réesayer");
            }
        }
        int[] tabCoord = {colonne, ligne};
        return (tabCoord);
    }

    public boolean verifAligne(int[] tabCoord) {        //On vérifie si il y a un alignement de couleur et s'il faut donné une médaille
        int colonne = tabCoord[0];
        int ligne = tabCoord[1];

        int s = grille[colonne][ligne];
        int nbLigne = 0, nbColonne = 0, nbDiag1 = 0, nbDiag2 = 0;

        for (int k = 0; k < 4; k++) {
            if (grille[k][ligne] == s) {
                nbLigne++;
            }
            if (grille[colonne][k] == s) {
                nbColonne++;
            }
            if (grille[k][k] == s) {
                nbDiag1++;
            }
            if (grille[3 - k][k] == s) {
                nbDiag2++;
            }

        }

        if ((s != 0) && (nbLigne == 4 || nbColonne == 4 || nbDiag1 == 4 || nbDiag2 == 4)) {
            switch (s) {
                case 1 -> {
                    medRouge = true;
                    System.out.print(pseudo + " a gagné une médaille rouge !\n");
                }

                case 2 -> {
                    medVerte = true;
                    System.out.print(pseudo + " a gagné une médaille verte !\n");
                }

                case 3 -> {
                    medJaune = true;
                    System.out.print(pseudo + " a gagné une médaille jaune !\n");
                }

                case 4 -> {
                    medBleue = true;
                    System.out.print(pseudo + " a gagné une médaille bleue !\n");
                }

            }
            return (true);

        }

        return (false);
    }

    public void videGrille() {              //vide la grille de son utilisateur
        grille = new int[4][4];
        System.out.println("La grille a été vidée\n\n");
    }

    public void tourJeu(Joueur adv) {           //Définie un tour pour un joueur 

        final String VIDE = "X";
        final String ROUGE = "\u001B[31m";
        final String VERT = "\u001B[32m";
        final String JAUNE = "\u001B[33m";
        final String BLEU = "\u001B[34m";

        String colors[] = {VIDE, ROUGE, VERT, JAUNE, BLEU};
        Random rand = new Random();

        if (!humain) {
            tourJeuIA(adv);
            return;
        }

        int x1 = rand.nextInt(1, colors.length);
        int x2 = rand.nextInt(1, colors.length);

        int[] tabCoul = new int[]{x1, x2};

        int Coul = choixCouleur(tabCoul);
        int[] tabCoord = placeCouleur(Coul);
        boolean VerifMed = verifAligne(tabCoord);
        afficher();
        if (VerifMed == true) {
            videGrille();
        }

        int reste;
        if (Coul == x1) {
            reste = x2;
        } else {
            reste = x1;
        }
        System.out.println(adv.pseudo + " doit placer le pion restant : " + nomCouleur(reste));

        int[] tabCoordAdv;
        if (adv.humain) {
            tabCoordAdv = adv.placeCouleur(reste);
        } else {
            tabCoordAdv = adv.placeCouleurIA(reste);
        }
        boolean VerifMedAdv = adv.verifAligne(tabCoordAdv);
        adv.afficher();
        if (VerifMedAdv == true) {
            adv.videGrille();
        }

    }

    public void afficherMedailles() {              //affiche les médailles déjà gagnées par le joueur
        System.out.print("Médailles de " + pseudo + " : ");
        if (medRouge) {
            System.out.print("Rouge ");
        }
        if (medVerte) {
            System.out.print("Verte ");
        }
        if (medJaune) {
            System.out.print("Jaune ");
        }
        if (medBleue) {
            System.out.print("Bleue ");
        }
        if (!medRouge && !medVerte && !medJaune && !medBleue) {
            System.out.print("aucune");
        }
        System.out.println();
    }

    public int verifTermine() {                 //Verification d'un potentiel gagnant ou perdant 
        if (medRouge == true && medVerte == true && medJaune == true && medBleue == true) {
            return 2;
        }
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (grille[i][j] == 0) {
                    return 0;
                }
            }
        }
        return 1;

    }

    public Joueur desigVainq(Joueur adv) {                     //Si quelqu'un à gagné, precise qui est le gagnant 
        if (this.verifTermine() == 2 || adv.verifTermine() == 1) {
            return this;
        }
        if (adv.verifTermine() == 2 || this.verifTermine() == 1) {
            return adv;
        }
        return null;

    }

    private String nomCouleur(int coul) {               //définit chaque couleur pour l'ordinateur 
        return switch (coul) {
            case 1 ->
                "Rouge(1)";
            case 2 ->
                "Vert(2)";
            case 3 ->
                "Jaune(3)";
            default ->
                "Bleu(4)";
        };
    }

    private boolean aMedaille(int coul) {               //Verifie si une médaille est déjà attribuée 
        return switch (coul) {
            case 1 ->
                medRouge;
            case 2 ->
                medVerte;
            case 3 ->
                medJaune;
            default ->
                medBleue;
        };
    }

    private int scoreLigne(int coul) {                  //donne un score à chaque ligne afin de déterminer la plus idéale 
        if (aMedaille(coul)) {
            return -1;
        }
        int ligne = coul - 1;
        int nb = 0;
        boolean libre = false;
        for (int c = 0; c < 4; c++) {
            int v = grille[c][ligne];
            if (v == 0) {
                libre = true;
            } else if (v == coul) {
                nb++;
            } else {
                return -1;
            }
        }
        return libre ? nb : -1;
    }

    private int colonneLibre(int ligne) {               //donne un score à chaque colonne afin de déterminer la plus idéale 
        for (int c = 0; c < 4; c++) {
            if (grille[c][ligne] == 0) {
                return c;
            }
        }
        return -1;
    }

    public int choixCouleurIA(int[] tabCoul, Joueur adv) {      //fait en sorte que l'ordinateur choisisse une couleur 
        Random rand = new Random();
        int s1 = scoreLigne(tabCoul[0]);
        int s2 = scoreLigne(tabCoul[1]);
        if (s1 > s2) {
            return tabCoul[0];
        }
        if (s2 > s1) {
            return tabCoul[1];
        }
        // égalité : on garde la couleur dont l'adversaire a encore besoin
        if (adv.aMedaille(tabCoul[0]) && !adv.aMedaille(tabCoul[1])) {
            return tabCoul[1];
        }
        if (adv.aMedaille(tabCoul[1]) && !adv.aMedaille(tabCoul[0])) {
            return tabCoul[0];
        }
        return tabCoul[rand.nextInt(2)];
    }

    public int[] placeCouleurIA(int coul) {                     //A l'aide de la couleur choisi, détermine les coordonnées idéales pour placer cette couleur, utilisation des scores données précédemment 
        int ligne = -1;
        int colonne = -1;

        if (scoreLigne(coul) >= 0) {
            // couleur utile : on avance dans sa ligne
            ligne = coul - 1;
            colonne = colonneLibre(ligne);
        } else {
            // couleur inutile : on la "jette" d'abord dans une ligne inutile
            for (int l = 0; l < 4 && colonne == -1; l++) {
                if (scoreLigne(l + 1) == -1 && colonneLibre(l) != -1) {
                    ligne = l;
                    colonne = colonneLibre(l);
                }
            }
            // sinon n'importe quelle case libre
            for (int l = 0; l < 4 && colonne == -1; l++) {
                if (colonneLibre(l) != -1) {
                    ligne = l;
                    colonne = colonneLibre(l);
                }
            }
        }

        grille[colonne][ligne] = coul;
        System.out.println(pseudo + " place le pion " + nomCouleur(coul)
                + " en ligne " + (ligne + 1) + ", colonne " + (colonne + 1));
        int[] tabCoord = {colonne, ligne};
        return tabCoord;
    }

    public void tourJeuIA(Joueur adv) {                     // Définie un tour pour l'ordinateur
        Random rand = new Random();
        int x1 = rand.nextInt(1, 5);
        int x2;
        do {
            x2 = rand.nextInt(1, 5);
        } while (x2 == x1);
        int[] tabCoul = {x1, x2};
        System.out.println("Voici les couleurs tirées ------> " + nomCouleur(x1) + " et " + nomCouleur(x2));

        int coul = choixCouleurIA(tabCoul, adv);
        System.out.println(pseudo + " choisit le pion " + nomCouleur(coul));
        int[] coord = placeCouleurIA(coul);
        afficher();
        if (verifAligne(coord)) {
            videGrille();
        }

        // l'adversaire place le pion restant sur sa grille
        int reste = (coul == x1) ? x2 : x1;
        System.out.println(adv.pseudo + " doit placer le pion restant : " + nomCouleur(reste));
        int[] coordAdv = adv.humain ? adv.placeCouleur(reste) : adv.placeCouleurIA(reste);
        adv.afficher();
        if (adv.verifAligne(coordAdv)) {
            adv.videGrille();
        }
    }
}

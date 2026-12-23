/*
 * TP Jeu
 * Alexandre Hannebicque
 * Andrea Lombardi
 * 06/11/26
 */
package tpjeu;


import java.util.Scanner;

/**
 *
 * @author alexandrehannebicque
 */
public class TpJEU {

    public static int menu() {
        //choix d'une opération par le joueur dans le menu 
        Scanner sc;
        int a = 0;
        sc = new Scanner(System.in);
        System.out.println("Que voulez vous faire ?");
        System.out.println("1 : Jouer seul ");
        System.out.println("2 : Jouer à deux");
        System.out.println("3 : Quitter");
        while (a < 1 || a > 3) {
            if (sc.hasNextInt()) {
                a = sc.nextInt();
            }
            sc.nextLine();
            if (a < 1 || a > 3) {
                System.out.println("Erreur, il faut taper 1, 2 ou 3");
            }
        }
        return a;
    }

    public static void main() {
        // TODO code application logic here
        switch (menu()) {                   
            case 1: {                                            //Le joueur joue contre un ordinateur
                Scanner sc = new Scanner(System.in);
                System.out.println("Quel est votre pseudo ?");
                Joueur joueur1 = new Joueur(sc.nextLine());
                Joueur ordi = new Joueur();

                joueur1.afficher();
                ordi.afficher();

                int TOUR = 0;
                while (true) {
                    System.out.println("  TOUR " + TOUR + "\n");
                    TOUR++;
                    if (TOUR % 2 == 0) {
                        joueur1.tourJeu(ordi);
                    } else {
                       ordi.tourJeuIA(joueur1);
                        
                    }

                    joueur1.afficherMedailles();
                    ordi.afficherMedailles();

                    int a = joueur1.verifTermine();
                    int b = ordi.verifTermine();

                    if (a != 0 || b != 0) {
                        Joueur x = joueur1.desigVainq(ordi);
                        System.out.println(x.pseudo + " a gagné la partie");
                        break;
                    }
                }
                break;
            }

            case 2: {                                           //Les deux joueurs jouent l'un contre l'autre
                String pseudo;
                Joueur joueur1, joueur2;
                Scanner sc = new Scanner(System.in);

                System.out.println("Joueur 1 : Quel est votre pseudo ?");
                pseudo = sc.nextLine();
                joueur1 = new Joueur(pseudo);

                System.out.println("Joueur 2 : Quel est votre pseudo ?");
                pseudo = sc.nextLine();
                joueur2 = new Joueur(pseudo);

                joueur1.afficher();
                joueur2.afficher();

                int TOUR = 0;
                while (true) {
                    System.out.println("  TOUR " + TOUR + "\n");
                    TOUR = TOUR + 1;
                    if (TOUR % 2 == 0) {
                        joueur1.tourJeu(joueur2);
                        //le 2e joueur ne joue que si la partie n'est pas déjà finie
                        if (joueur1.verifTermine() == 0 && joueur2.verifTermine() == 0) {
                            joueur2.tourJeu(joueur1);
                        }

                    } else {
                        joueur2.tourJeu(joueur1);
                        //le 2e joueur ne joue que si la partie n'est pas déjà finie
                        if (joueur1.verifTermine() == 0 && joueur2.verifTermine() == 0) {
                            joueur1.tourJeu(joueur2);
                        }
                    }
                    joueur1.afficherMedailles();
                    joueur2.afficherMedailles();

                    int a = joueur1.verifTermine();
                    int b = joueur2.verifTermine();

                    if (a != 0 || b != 0) {
                        Joueur x = joueur1.desigVainq(joueur2);
                        System.out.println(x.pseudo + " a gagné la partie");
                        break;
                    }
                }
                break;
            }
            case 3:                             //le programme se termine 
                break;

        }
        System.out.println("Au revoir");
    }
}

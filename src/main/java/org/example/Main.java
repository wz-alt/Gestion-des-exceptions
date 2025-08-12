package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<CompteBancaire> comptes = new ArrayList<>();

        while (true) {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Ajouter un compte");
            System.out.println("2. Supprimer un compte");
            System.out.println("3. Afficher tous les comptes");
            System.out.println("4. Dépôt");
            System.out.println("5. Retrait");
            System.out.println("6. Transfert");
            System.out.println("7. Quitter");

            System.out.print("Choix : ");
            int choix = sc.nextInt();
            sc.nextLine();

            try {
                switch (choix) {
                    case 1 -> {
                        System.out.print("Type (courant/epargne) : ");
                        String type = sc.nextLine();
                        System.out.print("Numéro : ");
                        String num = sc.nextLine();
                        System.out.print("Titulaire : ");
                        String tit = sc.nextLine();
                        System.out.print("Solde initial : ");
                        double solde = sc.nextDouble();
                        if (type.equalsIgnoreCase("courant")) {
                            System.out.print("Découvert autorisé : ");
                            double decouvert = sc.nextDouble();
                            comptes.add(new CompteCourant(num, tit, solde, decouvert));
                        } else {
                            System.out.print("Taux d’intérêt (ex : 0.05) : ");
                            double taux = sc.nextDouble();
                            comptes.add(new CompteEpargne(num, tit, solde, taux));
                        }
                    }
                    case 2 -> {
                        System.out.print("Numéro du compte à supprimer : ");
                        String supNum = sc.nextLine();
                        comptes.removeIf(c -> c.getNumero().equals(supNum));
                    }
                    case 3 -> comptes.forEach(CompteBancaire::afficherSolde);
                    case 4 -> {
                        System.out.print("Numéro du compte : ");
                        String num = sc.nextLine();
                        CompteBancaire c = chercherCompte(comptes, num);
                        System.out.print("Montant à déposer : ");
                        double m = sc.nextDouble();
                        c.deposer(m);
                    }
                    case 5 -> {
                        System.out.print("Numéro du compte : ");
                        String num = sc.nextLine();
                        CompteBancaire c = chercherCompte(comptes, num);
                        System.out.print("Montant à retirer : ");
                        double m = sc.nextDouble();
                        c.retirer(m);
                    }
                    case 6 -> {
                        System.out.print("Numéro expéditeur : ");
                        String exp = sc.nextLine();
                        CompteBancaire c1 = chercherCompte(comptes, exp);
                        System.out.print("Numéro destinataire : ");
                        String dest = sc.nextLine();
                        CompteBancaire c2 = chercherCompte(comptes, dest);
                        System.out.print("Montant à transférer : ");
                        double m = sc.nextDouble();
                        c1.retirer(m);
                        c2.deposer(m);
                    }
                    case 7 -> {
                        System.out.println("Au revoir !");
                        return;
                    }
                    default -> System.out.println("Choix invalide.");
                }
            } catch (FondsInsuffisantsException | CompteInexistantException e) {
                System.out.println("Erreur : " + e.getMessage());
            }
        }
    }

    public static CompteBancaire chercherCompte(List<CompteBancaire> comptes, String numero) throws CompteInexistantException {
        for (CompteBancaire c : comptes) {
            if (c.getNumero().equals(numero)) {
                return c;
            }
        }
        throw new CompteInexistantException("Compte " + numero + " introuvable.");
    }
}

package org.example;

import org.example.MetierProduitImpl;
import org.example.Produit;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        MetierProduitImpl metierProduitImpl = new MetierProduitImpl();
        Scanner scanner = new Scanner(System.in);
        int choix;
        do {
            System.out.println("/n====Menu======");
            System.out.println("1. Afficher liste des produits");
            System.out.println("2. Rechercher un produit");
            System.out.println("3. ajouter un produit");
            System.out.println("4. Supprimer un produit");
            System.out.println("5. quitter");
            System.out.println("Votre choix :");
            choix = scanner.nextInt();
            switch (choix) {
                case 1:
                    metierProduitImpl.getAll().forEach(System.out::println);
                    break;
                    case 2:
                        System.out.println("entrer id de produit:");
                        int idRecherche = scanner.nextInt();
                        Produit p=metierProduitImpl.findById(idRecherche);
                        if(p!=null){
                            System.out.println(p);
                        }else {
                            System.out.println("La produit  n'existe pas");
                        }
                        break;
                        case 3:
                            System.out.println("id de produit: ");
                            int id= scanner.nextInt();
                            scanner.nextLine();
                            System.out.println("nom de produit: ");
                            String nomProduit = scanner.nextLine();
                            System.out.println("marque");
                            String marque = scanner.nextLine();
                            System.out.println("prix");
                            double prix = scanner.nextDouble();
                            scanner.nextLine();
                            System.out.println("description");
                            String description = scanner.nextLine();
                            scanner.nextLine();
                            System.out.println("combien en stock");
                            int stock = scanner.nextInt();
                            scanner.nextLine();
                             metierProduitImpl.add(new Produit(id,nomProduit,marque,description,prix,stock));
                            System.out.println("produit ajouter par succes");
                            break;
                            case 4:
                                System.out.println("id de produit à supprimer : ");
                                int idSupprimer = scanner.nextInt();
                                metierProduitImpl.delete(idSupprimer);
                                System.out.println("produit supprimer par succes");
                                break;
                                case 5:
                                    System.out.println("quitter par succes");
                                    break;
                default:
                    System.out.println("choix invalide");


            }
        }while(choix!=5);
        scanner.close();

    }
}
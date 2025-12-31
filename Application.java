
package module;
import java.util.Scanner;

public class Application {

    public static void main(String[] args) {
        MetierProduitImpl metier = new MetierProduitImpl();
        Scanner sc = new Scanner(System.in);
        int choix;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Afficher la liste des produits");
            System.out.println("2. Rechercher un produit par id");
            System.out.println("3. Ajouter un nouveau produit");
            System.out.println("4. Supprimer un produit par id");
            System.out.println("5. Quitter");
            System.out.print("Votre choix : ");
            choix = sc.nextInt();
            sc.nextLine(); // Consommer le saut de ligne

            switch (choix) {
                case 1:
                    System.out.println("\n--- Liste des produits ---");
                    for (Produit p : metier.getAll()) {
                        System.out.println(p);
                    }
                    break;

                case 2:
                    System.out.print("Entrez l'id du produit : ");
                    long idRecherche = sc.nextLong();
                    Produit p = metier.findById(idRecherche);
                    if (p != null) {
                        System.out.println("Produit trouvé : " + p);
                    } else {
                        System.out.println("Produit non trouvé !");
                    }
                    break;

                case 3:
                    System.out.print("Id : ");
                    long id = sc.nextLong();
                    sc.nextLine(); // Consommer le saut de ligne
                    System.out.print("Nom : ");
                    String nom = sc.nextLine();
                    System.out.print("Marque : ");
                    String marque = sc.nextLine();
                    System.out.print("Prix : ");
                    double prix = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Description : ");
                    String desc = sc.nextLine();
                    System.out.print("Stock : ");
                    int stock = sc.nextInt();

                    Produit nouveau = new Produit(id, nom, marque, prix, desc, stock);
                    metier.add(nouveau);
                    break;

                case 4:
                    System.out.print("Entrez l'id du produit à supprimer : ");
                    long idSupp = sc.nextLong();
                    metier.delete(idSupp);
                    break;

                case 5:
                    System.out.println("Au revoir !");
                    break;

                default:
                    System.out.println("Choix invalide !");
            }

        } while (choix != 5);

        sc.close();
    }
}

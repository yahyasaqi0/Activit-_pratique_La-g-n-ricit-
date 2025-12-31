
package module;
import java.util.ArrayList;
import java.util.List;

public class MetierProduitImpl implements IMetier<Produit> {

    private List<Produit> produits = new ArrayList<>();

    @Override
    public void add(Produit p) {
        produits.add(p);
        System.out.println("Produit ajouté avec succès !");
    }

    @Override
    public List<Produit> getAll() {
        return produits;
    }

    @Override
    public Produit findById(long id) {
        for (Produit p : produits) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null; // retourne null si non trouvé
    }

    @Override
    public void delete(long id) {
        Produit p = findById(id);
        if (p != null) {
            produits.remove(p);
            System.out.println("Produit supprimé avec succès !");
        } else {
            System.out.println("Produit avec id " + id + " non trouvé.");
        }
    }
}

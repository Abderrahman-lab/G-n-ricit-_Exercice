package org.example;

import java.util.ArrayList;
import java.util.List;

public class MetierProduitImpl implements IMetier<Produit> {
    private List<Produit> produits=new ArrayList<>();
    @Override
    public List<Produit> getAll() {
        return produits;
    }
    @Override
    public void add(Produit p){
        produits.add(p);
    }
    @Override
    public Produit findById(int id) {
        for(Produit p:produits){
            if(p.getId()==id){
                return p;
            }
        }
        return null;
    }
    @Override
    public void delete(int id){
        produits.removeIf(p->p.getId()==id);
    }

}

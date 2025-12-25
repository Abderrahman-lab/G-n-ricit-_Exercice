package org.example;

import lombok.Getter;
@Getter
public class Produit {
    private long id;
    private String name;
    private String marque;
    private double prix;
    private String description;
    private int stock;

    public Produit(long id, String name, String marque, String description, double prix, int stock) {
        this.id = id;
        this.name = name;
        this.marque = marque;
        this.description = description;
        this.prix = prix;
        this.stock = stock;
    }

    @Override
    public String toString() {
        return "Produit{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", marque='" + marque + '\'' +
                ", prix=" + prix +
                ", description='" + description + '\'' +
                ", stock=" + stock +
                '}';
    }
}

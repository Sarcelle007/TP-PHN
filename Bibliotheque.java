package com.bibliotheque;

import java.util.Date;

public class Bibliotheque {
    public static void main(String[] args) {
        Livre livre = new Livre("L001", "Le Seigneur des Anneaux", "J.R.R. Tolkien", 1954, true, 5, 1178);
        Magazine magazine = new Magazine("M001", "Science & Vie", "Éditions Mondiales", 2023, true, 10, 1234);
        Journal journal = new Journal("J001", "Le Monde", "Le Monde SA", 2023, true, 3, new Date());
        Disque disque = new Disque("D001", "Abbey Road", "The Beatles", 1969, true, 2, 47);

        livre.afficherDetails();
        magazine.afficherDetails();
        journal.afficherDetails();
        disque.afficherDetails();
    }
}
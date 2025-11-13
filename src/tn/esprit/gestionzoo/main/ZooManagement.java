package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.*;


public class ZooManagement {

    public static void main(String[] args) {
        Animal lion = new Animal("Felidae", "Lion", 5, true);
        Animal tiger = new Animal("Felidae", "Tiger", 3, true);
        Animal elephant = new Animal("Elephantidae", "Elephant", 8, true);

        Zoo myZoo = new Zoo("Belvedere", "Tunis", 10);

        System.out.println(myZoo.addAnimal(lion));
        System.out.println(myZoo.addAnimal(tiger));
        System.out.println(myZoo.addAnimal(elephant));

        System.out.println("Animaux dans le zoo:");
        myZoo.displayAnimals();

        System.out.println(myZoo.searchAnimal(new Animal("Felidae", "Lion", 0, true)));
        System.out.println(myZoo.searchAnimal(new Animal("Felidae", "Bear", 0, true)));

        System.out.println("Suppression du lion : " + myZoo.removeAnimal(lion));
        myZoo.displayAnimals();

        System.out.println("Le zoo est-il plein ? " + myZoo.isZooFull());
        Zoo zoo2 = new Zoo("Zoo2", "Carthage", 3);
        zoo2.addAnimal(new Animal("Felidae", "Panther", 2, true));

        System.out.println("\nLe zoo avec le plus d'animaux : " + Zoo.comparerZoo(myZoo, zoo2).toString());
        Dolphin flipper = new Dolphin("Delphinidae", "Flipper", 5, true, "Ocean", 10.5f);
        Penguin pingu = new Penguin("Spheniscidae", "Pingu", 4, false, "Arctic", 20.0f);
        Aquatic aquatic1 = new Aquatic("Pisces", "Nemo", 9, false, "Ocean");

        System.out.println(flipper);
        System.out.println(pingu);

        aquatic1.swim();
    }
}

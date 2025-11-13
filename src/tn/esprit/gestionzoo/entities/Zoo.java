package tn.esprit.gestionzoo.entities;

public class Zoo {
    private Animal[] animals;
    private String name;
    private String city;
    private int nbrCages;
    private int animalCount;

    public Zoo(String name, String city, int nbrCages) {
        setName(name);
        this.animals = new Animal[nbrCages];
        this.city = city;
        this.nbrCages = nbrCages;
        this.animalCount = 0;
    }
    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        } else {
            System.out.println("Le nom du zoo ne peut pas être vide. Attribution d'un nom par défaut.") ;
            this.name = "Zoo Inconnu" ;
        }
    }
    public boolean addAnimal(Animal animal) {
        if (isZooFull()) {
            System.out.println("Le zoo est plein !");
            return false;
        }
        if (searchAnimal(animal) != -1) {
            System.out.println("Animal déjà présent !");
            return false;
        }
        animals[animalCount] = animal;
        animalCount++;
        return true;
    }
    public void displayAnimals() {
        if (animalCount == 0) {
            System.out.println("Le zoo est vide.");
        } else {
            for (int i = 0; i < animalCount; i++) {
                System.out.println(animals[i]);
            }
        }
    }
    public int searchAnimal(Animal animal) {
        for (int i = 0; i < animalCount; i++) {
            if (animals[i].getName().equals(animal.getName())) {
                return i;
            }
        }
        return -1;
    }
    public boolean isZooFull() {
        return animalCount >= nbrCages;
    }
    public boolean removeAnimal(Animal animal) {
        int index = searchAnimal(animal);
        if (index != -1) {
            for (int i = index; i < animalCount - 1; i++) {
                animals[i] = animals[i + 1];
            }
            animals[--animalCount] = null;
            return true;
        }
        return false;
    }
    public static Zoo comparerZoo(Zoo z1, Zoo z2) {
        return (z1.animalCount > z2.animalCount) ? z1 : z2;
    }
    @Override
    public String toString() {
        return "Zoo{name='" + name + "', city='" + city + "', cages=" + nbrCages + ", animals=" + animalCount + "}";
    }
}

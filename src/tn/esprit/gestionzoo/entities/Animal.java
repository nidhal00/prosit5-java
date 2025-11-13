package tn.esprit.gestionzoo.entities;

public class Animal {
    protected String family;
    protected String name;
    protected int age;
    protected boolean isMammal;

    public Animal(String family, String name, int age, boolean isMammal) {
        this.family = family;
        this.name = name;
        this.isMammal = isMammal;
        setAge(age);
    }
    public String getName() {
        return name;
    }

    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        } else {
            System.out.println("L'âge d'un animal ne peut pas être négatif.");
            this.age = 0;
        }
    }
    @Override
    public String toString() {
        return "Animal{family='" + family + "', name='" + name + "', age=" + age + ", mammal=" + isMammal + "}";
    }
}


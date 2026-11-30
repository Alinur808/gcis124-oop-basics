enum Species {
    DOG,
    CAT,
    TIGER;
}

public class PetSpecialFunction {
    private String name;
    private int age;
    private Species species;

    // constructor
    public PetSpecialFunction(String name, int age, Species species) {
        this.name = name;
        this.age = age;
        this.species = species;
    }

    @Override
    public String toString() {
        return name + " is a " + age + " year old " + species + ".";
    }

    public static void main(String[] args) {
        PetSpecialFunction obj = new PetSpecialFunction("Tom", 13, Species.TIGER);
        System.out.println(obj.toString()); // calls toString()
    }
}

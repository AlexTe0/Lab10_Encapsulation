//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Animal Animal = new Animal();
        Vet Vet = new Vet();
        Adopter Adopter = new Adopter();
        AnimalFood Food = new AnimalFood();

        Animal.setName("Cicerone");
        Animal.setAge(3);
        Animal.setFavoriteFood("Chicken Wings");
        Animal.setFavoriteActivity("Ghost hunting");
        Animal.setHealthLevel(9);
        Animal.setHungerLevel(5);
        Animal.setMood(10);
        Animal.setType("Dog");
        Animal.setBreed("Maidanez");
        Animal.setColor("Brown");
        Animal.setWeight(22.5);
        Animal.setGender("Male");

        System.out.println("The animal's name is " + Animal.getName());
        System.out.println("Cicerone's age is " + Animal.getAge());
        System.out.println("Cicerone's favorite food is "+ Animal.getFavoriteFood());
        System.out.println("Cicerone's favorite activity is " +Animal.getFavoriteActivity() +" ...Zoinks!");
        System.out.println("Cicerone's health level is " + Animal.getHealthLevel());
        System.out.println("Cicerone's hunger level is "+ Animal.getHungerLevel());
        System.out.println("Cicerone's overall mood is " +Animal.getMood());
        System.out.println("Cicerone is a " + Animal.getType());
        System.out.println("Cicerone is a proud "+ Animal.getBreed());
        System.out.println("Cicerone is " +Animal.getColor());
        System.out.println("Cicerone weights "+ Animal.getWeight());
        System.out.println("Cicerone is a " +Animal.getGender());
        System.out.println();

        Vet.setName("Ciuflea Spataru");
        Vet.setSpecialization("scam...said Cicerone");

        System.out.println("The vet's name is " +Vet.getName());
        System.out.println("The vet is a " +Vet.getSpecialization());
        System.out.println();

        Adopter.setName("Maricica Biciclista");
        Adopter.setMoney(101.50);

        System.out.println("The adopter is called " +Adopter.getName());
        System.out.println("Maricica has the outstanding amount of " +Adopter.getMoney() +" lei");
        System.out.println();

        Food.setName("Scooby Snack");
        Food.setPrice(15.5);
        Food.setQuantity(50.8);

        System.out.println("The Food's name is " +Food.getName());
        System.out.println("The Scooby Snacks cost only " +Food.getPrice() +" lei/200g ...heh, almost free");
        System.out.println("There are only " +Food.getQuantity() +" kgs left");

    }
}
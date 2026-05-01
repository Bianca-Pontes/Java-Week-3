public class GameCharacter {
    public static void main(String[] args) {

        //Same method but different parameters - Overloading method

        attack();

        attack("crossbow");

        int remainingHealth = calculateHealth(55);

        //Printing out the statement with the remaining health

        System.out.println("Remaining health is: " + remainingHealth);

    }

    //creating inner block to display the method with nothing inside the parameters

    public static void attack () {
        System.out.println("Player attacks with their hands");

    }

    //creating inner block to display the method with the weapon inside the parameters

    public static void attack(String weapon) {
        System.out.println("Player attacks with " + weapon);
    }

    public static int calculateHealth (int damage) {
        int health = 100; //local variable
        return health - damage;
    }
}

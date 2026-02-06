public class Cafe {

    String name;
    boolean isOpen;
    int numberOfPastries;

    public Cafe (){
    System.out.println("Hello World! Good luck on your exams!");

    name = "Coding Cafe";
    isOpen = false;
    numberOfPastries = 43;

    System.out.println("Welcome to " + name + "! It is " + isOpen + " that we are open. We have " + numberOfPastries +
            " pastries!");

    numberOfPastries = 45;

    System.out.println("Welcome to " + name + "! It is " + isOpen + " that we are open. We have " + numberOfPastries +
                " pastries!");

    randomBakeBatch();
    FlavorOfTheDay("Chocolate");
    countBeans();
    baristaChoice();

    Coffee blairCoffee = new Coffee(203,"chocolate", false);
    blairCoffee.printInfo();

    Coffee myCoffee = new Coffee(204,"vanilla",true);
    myCoffee.printInfo();
}


    public static void main(String[] args) {
    Cafe cafe = new Cafe ();
    }

    public void randomBakeBatch(){
        int randomInt = (int)(Math.random() * 26);
        System.out.println("We are baking " + randomInt + " pastries today!");
    }

    public void FlavorOfTheDay(String flavor){
        System.out.println("Today's special syrup flavor is " + flavor + ".");
    }

    public void countBeans(){
        for (int i = 10; i <= 18; i = i + 2){
           System.out.println(i);
        }

        for (int i = 30; i <= 150; i = i + 30) {
            System.out.println(i);
        }

        for (int i = 6; i >= 1; i = i - 1){
            System.out.println(i);
        }

    }

    public void baristaChoice(){
        double randomNum = Math.random();

        if (randomNum < 25){
            System.out.println("The barista recommends a caramel flavor latte.");
        } else if (randomNum < 50){
            System.out.println("The barista recommends a vanilla flavor late");
        } else if (randomNum < 75){
            System.out.println("The barista recommends a hazelnut flavor latte");
        } else if (randomNum < 100){
            System.out.println("The barista recommends a pumpkin flavor latte");
        }


    }


}

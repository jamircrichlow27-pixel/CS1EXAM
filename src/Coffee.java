public class Coffee {

    int orderNumber;
    String beanFlavor;
    boolean isIced;

    public Coffee(int orderNumber, String beanFlavor, boolean isIced){

        this.orderNumber = orderNumber;
        this.beanFlavor = beanFlavor;
        this.isIced = isIced;
    }

    public void printInfo(){

        System.out.println("Coffee order:");
        System.out.println("Order: " + orderNumber);
        System.out.println("Flavor: " + beanFlavor);
        System.out.println("Ice: " + isIced);
    }

}

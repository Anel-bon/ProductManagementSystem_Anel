public class Main {
    public static void main(String[] args) {

        System.out.println("===== PRODUCT MANAGEMENT SYSTEM =====");

        Product[] products = new Product[5];


        products[0] = new Product();
        products[0].setName("Bluetooth Speaker");
        products[0].setCategory("Audio");
        products[0].setPrice(32000.0);


        products[1] = new Product("Coffee Maker", "Kitchen", 28500.0);


        products[2] = new Product();
        products[2].setName("Notebook Set");
        products[2].setCategory("Stationery");
        products[2].setPrice(4500.0);


        products[3] = new Product("Mechanical Keyboard", "Computer Accessories", 22000.0);


        products[4] = new Product("Sports Backpack", "Sports", 19500.0);

        System.out.println();

        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i]);
        }
    }
}
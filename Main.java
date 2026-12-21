public class Main {
    public static void main(String[] args) {
        Product[] products = new Product[5];

        products[0] = new Product();
        products[0].setName("Tablet");
        products[0].setCategory("Electronics");
        products[0].setPrice(250000.0);
        products[1] = new Product("Desk", "Furniture", 60000.0);
        products[2] = new Product();
        products[2].setName("Pen set");
        products[2].setCategory("Stationery");
        products[2].setPrice(2500.0);
        products[3] = new Product("Keyboard", "Electronics", 20000.0);
        products[4] = new Product("Bag", "Accessories", 15000.0);

        System.out.println("===== PRODUCT MANAGEMENT SYSTEM =====");
        System.out.println();

        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i]);
        }
    }
}

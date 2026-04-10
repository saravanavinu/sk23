import java.util.Scanner;


class Product {
    int productId;
    String productName;
    double price;
    Product next;

    Product(int productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.next = null;
    }
}


class ShoppingCart {
    Product head;

    
    void addProduct(int id, String name, double price) {
        Product newProduct = new Product(id, name, price);

        if (head == null) {
            head = newProduct;
        } else {
            Product temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newProduct;
        }
        System.out.println("Product added to cart successfully!");
    }

  
    void viewCart() {
        if (head == null) {
            System.out.println("Cart is empty!");
            return;
        }

        Product temp = head;
        System.out.println("\n--- Cart Items ---");
        while (temp != null) {
            System.out.println("ID: " + temp.productId +
                               ", Name: " + temp.productName +
                               ", Price: " + temp.price);
            temp = temp.next;
        }
    }
}

class Main 
{
    public static void main(String[] args)
	{
        Scanner sc = new Scanner(System.in);
        ShoppingCart cart = new ShoppingCart();

        int choice;

        do {
            System.out.println("\n===== Shopping Cart Menu =====");
            System.out.println("1. Add Product");
            System.out.println("2. View Cart");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();
                    sc.nextLine(); // clear buffer

                    System.out.print("Enter Product Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    cart.addProduct(id, name, price);
                    break;

                case 2:
                    cart.viewCart();
                    break;

                case 3:
                    System.out.println("Exiting... Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 3);

        sc.close();
    }
}
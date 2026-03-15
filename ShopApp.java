// كلاس المنتج: لتعريف خصائص السلعة وتغليف بياناتها
class Product {
    private String name;
    private int price;
    private boolean inStock;

    public Product(String name, int price, boolean inStock) {
        this.name = name;
        this.price = price;
        this.inStock = inStock;
    }

    // Getters للوصول للبيانات المحمية
    public String getName() { return name; }
    public int getPrice() { return price; }
    public boolean isInStock() { return inStock; }
}

// كلاس العميل: يحتوي على منطق الشراء (Business Logic)
class Customer {
    private int balance;
    private int itemsCount;

    public Customer(int balance) {
        this.balance = balance;
        this.itemsCount = 0;
    }

    // ميثود مركزية لعملية الشراء تمنع تكرار الكود (DRY Principle)
    public void buyProduct(Product product) {
        // التحقق من التوفر في المخزن
        if (!product.isInStock()) {
            System.out.println("❌ " + product.getName() + " is out of stock.");
            return;
        }

        // التحقق من الرصيد
        if (this.balance >= product.getPrice()) {
            this.balance -= product.getPrice();
            this.itemsCount++;
            System.out.println("✅ " + product.getName() + " purchased! Remaining balance: " + this.balance);
        } else {
            System.out.println("⚠️ Not enough balance to buy " + product.getName());
        }
    }
}


public class ShopApp {
    public static void main(String[] args) {

        Customer myCustomer = new Customer(100);

        Product phone = new Product("Smartphone", 150, true);
        Product book = new Product("Clean Code Book", 30, true);
        Product laptop = new Product("Laptop", 1200, false);

        // تنفيذ العمليات بشكل نظيف ومختصر
        System.out.println("--- Starting Transactions ---");

        myCustomer.buyProduct(phone);  
        myCustomer.buyProduct(book);
        myCustomer.buyProduct(laptop);

        System.out.println("--- Transactions Ended ---");
    }
}
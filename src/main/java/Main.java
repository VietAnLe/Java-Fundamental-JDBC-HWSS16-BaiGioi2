import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();
        products.add(new Product("Laptop", 1500.0));
        products.add(new Product("Chuot", 45.0));
        products.add(new Product("Ban phim", 120.0));
        products.add(new Product("USB Hub", 25.0));

        ProductProcessor processor = new ProductProcessorImp();

        // Kiem tra san pham dat tien
        if (processor.hasExpensiveProduct(products)) {
            System.out.println("Sản phầm có giá > 100:");
            Predicate<Product> isExpensive = p -> p.getPrice() > 100;
            for (Product p : products) {
                if (isExpensive.test(p)) System.out.println("  " + p);
            }
        } else {
            System.out.println("Không có sản phẩm đắt tiền!");
        }

        // Tong gia tri
        double total = processor.calculateTotalValue(products);
        System.out.println("Tổng giá trị: " + total);

        // In danh sach
        System.out.println("Danh sách sản phẩm: ");
        ProductProcessor.printProductList(products);
    }
}
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;
public class Main {
    public static void main(String[] args) {

        // Tạo danh sách sản phẩm
        List<Product> products = Arrays.asList(
                new Product("Laptop Dell XPS 13",      1200.00),
                new Product("Chuột Logitech MX Master",  85.00),
                new Product("Bàn phím Keychron K2",     150.00),
                new Product("USB Hub 7 cổng",            45.00),
                new Product("Màn hình LG 27\" 4K",      350.00),
                new Product("Tai nghe Sony WH-1000XM5", 280.00),
                new Product("Webcam Logitech C920",      79.00),
                new Product("SSD Samsung 1TB",          110.00)
        );

        ProductProcessor processor = new ProductProcessorImpl();

        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║        🛍  QUẢN LÝ SẢN PHẨM  🛍              ║");
        System.out.println("╚══════════════════════════════════════════════╝");

        // ── In toàn bộ danh sách (static method) ──────
        System.out.println("\n📋 DANH SÁCH SẢN PHẨM:");
        ProductProcessor.printProductList(products);   // gọi qua tên interface

        // ── Kiểm tra sản phẩm đắt tiền (default method) ──
        System.out.println("\n💰 KIỂM TRA SẢN PHẨM ĐẮT TIỀN (> 100$):");
        boolean hasExpensive = processor.hasExpensiveProduct(products); // default method

        if (hasExpensive) {
            // Dùng Predicate + Stream để lọc và in
            Predicate<Product> isExpensive = p -> p.getPrice() > 100;
            List<Product> expensiveList = products.stream()
                    .filter(isExpensive)               // Stream: filter với Predicate
                    .sorted((a, b) -> Double.compare(  // Stream: sorted giảm dần
                            b.getPrice(), a.getPrice()))
                    .collect(Collectors.toList());     // Stream: collect

            System.out.printf("✔ Có %d sản phẩm đắt tiền:%n", expensiveList.size());
            expensiveList.forEach(p ->                 // forEach
                    System.out.println("  🔸 " + p));
        } else {
            System.out.println("✘ Không có sản phẩm đắt tiền.");
        }

        // ── Tính tổng giá trị (abstract method) ───────
        System.out.println("\n📊 TỔNG GIÁ TRỊ SẢN PHẨM:");
        double total = processor.calculateTotalValue(products); // abstract method
        System.out.println("─".repeat(45));
        System.out.printf("  Số lượng sản phẩm : %d%n",       products.size());
        System.out.printf("  Tổng giá trị      : %,.2f$%n",   total);
        System.out.printf("  Giá trung bình    : %,.2f$%n",
                products.stream()
                        .mapToDouble(Product::getPrice)
                        .average()
                        .orElse(0));
        System.out.println("─".repeat(45));
    }
}
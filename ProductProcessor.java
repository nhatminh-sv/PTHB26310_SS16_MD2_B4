import java.util.List;
import java.util.function.Predicate;
interface ProductProcessor {

    // Abstract method — bắt buộc lớp con phải cài đặt
    double calculateTotalValue(List<Product> products);

    // Static method — gọi trực tiếp qua tên interface
    static void printProductList(List<Product> products) {
        System.out.println("─".repeat(45));
        System.out.printf("%-4s %-28s | %s%n", "STT", "Tên sản phẩm", "Giá");
        System.out.println("─".repeat(45));
        for (int i = 0; i < products.size(); i++) {
            System.out.printf("%-4d %s%n", i + 1, products.get(i));
        }
        System.out.println("─".repeat(45));
        System.out.printf("Tổng: %d sản phẩm%n", products.size());
    }

    // Default method — có sẵn implementation, lớp con dùng hoặc override tùy ý
    default boolean hasExpensiveProduct(List<Product> products) {
        // Dùng Predicate<Product> để lọc
        Predicate<Product> isExpensive = p -> p.getPrice() > 100;
        return products.stream()
                .anyMatch(isExpensive);   // Stream: anyMatch
    }
}

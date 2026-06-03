import java.util.List;
class ProductProcessorImpl implements ProductProcessor {

    // Cài đặt abstract method — tính tổng giá trị
    @Override
    public double calculateTotalValue(List<Product> products) {
        return products.stream()
                .mapToDouble(Product::getPrice)  // Stream: mapToDouble
                .sum();                          // Stream: sum
    }
}
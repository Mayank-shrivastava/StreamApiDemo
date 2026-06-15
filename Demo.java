import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

class ProductDto {
    private String name;
    private String price;

    public ProductDto(String name, double price) {
        this.name = "PRODUCT:" + name;
        this.price = "PRICE:" + price;
    }

    public String getName() {
        return name;
    }

    public String getPrice() {
        return price;
    }
}
class Product {
    private final String name;
    private final double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}
public class Demo {
    public static void main(String[] args) {
        Product[] products = {
            new Product("Product 1", 100),
            new Product("Product 2", 200),
            new Product("Product 3", 300)
        };

        List<Product> productList = Arrays.asList(products);

        // normally going to the data store and asking for the data one by one by index
        for (int i = 0; i < productList.size(); i++) {
            System.out.println(productList.get(i).getName() + " - " + productList.get(i).getPrice());
        }

        // Stream based processing
        productList.stream().forEach(p -> System.out.println(p.getName() + " - " + p.getPrice())); 
        // forEach is the terminal operation no sink is needed

        // map is the non-terminal operation sink is created

        // i want to print only those product which has price < 250
        productList.stream().filter(p -> p.getPrice() > 250).forEach(System.out::println); // method referencing :: 

        double discount = 0.1;

        productList.stream().map(p -> p.getPrice() * (1-discount)).forEach(price -> System.out.println(price));


        productList.stream().map(p -> {
            ProductDto dto = new ProductDto(p.getName(), p.getPrice());
            return dto;
        }).forEach(productDto -> System.out.println(productDto.getName() + "--------" + productDto.getPrice()));

        productList.stream().map(p -> new ProductDto(p.getName(), p.getPrice()))
        .forEach(productDto -> System.out.println(productDto.getName() + "--------" + productDto.getPrice()));

        List<ProductDto> productDtoList = productList.stream().map(p -> new ProductDto(p.getName(), p.getPrice()))
        .collect(Collectors.toList());

        List<Product> list2 = productList.stream().filter(p -> p.getPrice() < 250).collect(Collectors.toList());

        Optional<Product> f =  productList.stream().findFirst(); // productList.get(0) -> another approach

        if (f.isPresent()) {
            System.out.println(f.get().getName() + "-----------" + f.get().getPrice());
        }

        int sum = productList.stream().mapToInt(p -> (int)p.getPrice()).sum();

        // sum, min, max -> modification of reduce functions
        System.out.println(sum);

        double sum2 = productList.stream().map(p -> p.getPrice()).reduce(0.0, Double::sum);
        // or
        double sum3 = productList.stream().map(p -> p.getPrice()).reduce(0.0, (startingValue, newValue) -> startingValue + newValue);

        int min = productList.stream().map(p -> (int)p.getPrice()).reduce(Integer.MAX_VALUE, (startingValue, newValue) -> Math.min(startingValue, newValue));

        System.out.println(min);

        // using the collect function we can try to create data with different data structures
        Map<String, Double> productMap = productList.stream().collect(Collectors.toMap((p -> p.getName()), (p -> p.getPrice()))); // lambda expression

        // short method
        Map<String, Double> productMap2 = productList.stream().collect(Collectors.toMap(Product::getName, Product::getPrice)); // method referencing

        boolean allMatch = productList.stream().allMatch(pr -> pr.getPrice() > 100); // check if the price of all products in the list is 100 or not
        System.out.println(allMatch);

        boolean anyMatch = productList.stream().anyMatch(pr -> pr.getPrice() > 100); 
        System.out.println(anyMatch);

        boolean noneMatch = productList.stream().noneMatch(pr -> pr.getPrice() > 100);
        System.out.println(noneMatch);

        long count = productList.stream().count();
        System.out.println(count);

        List<Product> limited = productList.stream().skip(1).limit(2).collect(Collectors.toList());
        limited.stream().forEach(p -> System.out.println(p.getName() + "------" + p.getPrice()));
        

        // parallel streams
        productList.stream().parallel().forEach(p -> System.out.println(p.getName() + "-----" + p.getPrice()));

        // infinite streams
        Stream.generate(Math::random).limit(10).forEach(System.out::println); // infinite stream of data with limit of 10 data

        // dropWhile, takeWhile
        
    }
}


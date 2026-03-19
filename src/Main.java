import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Product p1 = new Product(1L, "Book A", "Books", 120.0);
        Product p2 = new Product(2L, "Book B", "Books", 90.0);
        Product p3 = new Product(3L, "Toy Car", "Baby", 50.0);
        Product p4 = new Product(4L, "T-Shirt", "Boys", 80.0);
        Product p5 = new Product(5L, "Shoes", "Boys", 100.0);

        List<Product> products = List.of(p1, p2, p3, p4, p5);
        Customer c1 = new Customer(1L, "Mario", 2);
        Customer c2 = new Customer(2L, "Luca", 1);
        Order o1 = new Order(
                1L,
                "Delivered",
                LocalDate.of(2021, 2, 10),
                LocalDate.of(2021, 2, 15),
                List.of(p1, p3),
                c1
        );

        Order o2 = new Order(
                2L,
                "Delivered",
                LocalDate.of(2021, 3, 5),
                LocalDate.of(2021, 3, 10),
                List.of(p4, p5),
                c1
        );

        Order o3 = new Order(
                3L,
                "Pending",
                LocalDate.of(2021, 1, 20),
                LocalDate.of(2021, 1, 25),
                List.of(p2),
                c2
        );

        List<Order> orders = List.of(o1, o2, o3);
        // ESERCIZIO 1
        List<Product> esercizio1 = products.stream()
                .filter(p -> p.getCategory().equals("Books"))
                .filter(p -> p.getPrice() > 100)
                .toList();

        System.out.println("ESERCIZIO 1");
        System.out.println(esercizio1);
        // ESERCIZIO 2
        List<Order> esercizio2 = orders.stream()
                .filter(o -> o.getProducts().stream()
                        .anyMatch(p -> p.getCategory().equals("Baby")))
                .toList();

        System.out.println("\nESERCIZIO 2");
        System.out.println(esercizio2);
        // ESERCIZIO 3
        List<Product> esercizio3 = products.stream()
                .filter(p -> p.getCategory().equals("Boys"))
                .map(p -> new Product(
                        p.getId(),
                        p.getName(),
                        p.getCategory(),
                        p.getPrice() * 0.9
                ))
                .toList();
        System.out.println("\nESERCIZIO 3");
        System.out.println(esercizio3);
        // ESERCIZIO 4
        LocalDate start = LocalDate.of(2021, 2, 1);
        LocalDate end = LocalDate.of(2021, 4, 1);

        List<Product> esercizio4 = orders.stream()
                .filter(o -> o.getCustomer().getTier() == 2)
                .filter(o -> !o.getOrderDate().isBefore(start) && !o.getOrderDate().isAfter(end))
                .flatMap(o -> o.getProducts().stream())
                .toList();

        System.out.println("\nESERCIZIO 4");
        System.out.println(esercizio4);
    }
}

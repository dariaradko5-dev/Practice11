import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Task3 {
    List<Sale> sales = List.of(
            new Sale("a@ex.com", "Tea", 120),
            new Sale("b@ex.com", "Cake", 200),
            new Sale("a@ex.com", "Tea", 120),
            new Sale("c@ex.com", "Coffee", 150),
            new Sale("b@ex.com", "Cake", 200)
    );
    Map<String, Integer> customerSpending = sales.stream()
            .collect(Collectors.groupingBy(
                    Sale::customerEmail,
                    Collectors.summingInt(Sale::cents)
            ));
   return customerSpending.entrySet().stream()
            .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
            .limit(3)
            .toList();
}

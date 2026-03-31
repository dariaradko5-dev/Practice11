import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Task1 {
    private final List<Book> books = List.of(
            new Book("Clean Code", "Robert Martin", 2008, List.of("clean", "practice", "java")),
            new Book("Effective Java", "Joshua Bloch", 2018, List.of("java", "best", "api")),
            new Book("Modern Java", "Nicolai Parlog", 2020, List.of("java", "streams", "records")),
            new Book("Java Concurrency", "Brian Goetz", 2006, List.of("concurrency", "java"))
    );

    public List<String> filteredBooks() {
        return books.stream()
                .filter(book -> book.year() > 2015)
                .map(Book::title)
                .map(String::toUpperCase)
                .filter(w -> w.length() > 3)
                .sorted()
                .toList();
    }

    public List<String> uniqueTags() {
        return books.stream()
                .flatMap(book -> book.tags().stream())
                .distinct()
                .sorted()
                .toList();
    }
    public List<Map.Entry<String, Long>> tags(int n) {
        Map<String, Long> tagFrequency = books.stream()
                .flatMap(book -> book.tags().stream())
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ));

        return tagFrequency.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed()
                        .thenComparing(Map.Entry.comparingByKey()))
                .limit(n)
                .toList();
    }

}


import java.util.List;

    public class Main {
        public static void main(String[] args) {
            Task1 task = new Task1();
            List<String> result = task.filteredBooks();
            System.out.println(result);
            List<String> uniqueTags = task.uniqueTags();
            System.out.println(uniqueTags);
            List<String> topTags = task.tags(8).stream().map(entry -> entry.getKey() + ": " + entry.getValue()).toList();
            System.out.println(topTags);
            List<String> tags=task.tags(2).stream().map(entry -> entry.getKey() + ": " + entry.getValue()).toList();
            System.out.println(tags);
        }
    }


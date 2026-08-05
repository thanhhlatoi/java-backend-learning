import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CollectionDemo {
    public static void main(String[] args) {
        List<String> skills = new ArrayList<String>();
        skills.add("Java");
        skills.add("SQL");
        skills.add("Spring Boot");

        for (String skill : skills) {
            System.out.println(skill);
        }

        Map<String, Integer> scores = new HashMap<String, Integer>();
        scores.put("Java", 8);
        scores.put("SQL", 7);
        scores.put("Spring", 6);

        System.out.println("Java score: " + scores.get("Java"));
    }
}

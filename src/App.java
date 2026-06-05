
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class App {

    public static void main(String[] args) throws Exception {
        List<String> students = new ArrayList<>();
        students.add("Luis");
        students.add("Marcos");
        students.add("Camila");

        System.out.println(students);

        for (String student : students) {
            System.out.println(student);
        }

        Set<String> teachers = new HashSet<>();
        teachers.add("Jorge");
        teachers.add("Francisco");
        teachers.add("Lina");
        teachers.add("Jorge");

        System.out.println(teachers);

        Map<Integer, String> parents = new HashMap<>();
        parents.put(1, "Carmen");
        parents.put(2, "Ricardo");
        System.out.println(parents);

        List<Course> courses = new ArrayList<>();

        courses.add(new Course("SI400", "Database desing", 4));
        courses.add(new  Course("SI700", "Mobile development", 5));
        courses.add(new Course("SI707", "Web development", 4));

        for (Course course : courses) {
            System.err.println(course);
        }
    }
}

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

class Student {
    String name;
    int score;

    Student(String name, int score) {
        this.name = name;
        this.score = score;
    }
}

public class StudentRanking {
    public static void main(String[] args) {
        Set<Student> students = new TreeSet<>(
            Comparator.comparingInt(s -> -s.score)
        );

        students.add(new Student("Ali", 90));
        students.add(new Student("John", 75));
        students.add(new Student("Bob", 85));

        students.forEach(s ->
            System.out.println(s.name + ": " + s.score)
        );
    }
}

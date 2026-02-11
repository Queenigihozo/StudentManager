import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        StudentManager manager = new StudentManager();
        Map<Integer, String> students = new HashMap<>();
        manager.addStudent(students, 101, "King");
        manager.addStudent(students, -1, "Anne");
        manager.addStudent(students, 200, null);
        manager.addStudent(students, 201, " ");
        manager.addStudent(students, 150, "Aimee");
        manager.sortStudents(students);
        manager.searchStudent(students, 101);
        manager.searchStudent(students, 999);
        manager.findStudentWithHighestId(students);
        manager.findStudentWithLowestId(students);
        manager.removeStudent(students, 150);
        manager.removeStudent(students, 500);
    }
}

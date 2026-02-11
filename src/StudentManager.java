import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

public class StudentManager {
    public void addStudent(Map<Integer, String> students, int studentId, String name) {
        try {
            if (studentId <= 0) {
                throw new IllegalArgumentException("Student ID cannot be negative!");
            }

            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException("Name cannot be empty!");
            }

            students.put(studentId, name.trim());
            System.out.println("Student added: ID = " + studentId + ", Name = " + name);

        } catch (NullPointerException e) {
            System.out.println("Error: Null key or value!");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println();
    }

    public void sortStudents(Map<Integer, String> students) {
        TreeMap<Integer, String> sorted = new TreeMap<>(students);

        System.out.println("Students sorted by ID:");
        for (Map.Entry<Integer, String> entry : sorted.entrySet()) {
            System.out.println("ID = " + entry.getKey() + ", Name = " + entry.getValue());
        }
        System.out.println();
    }

    public void searchStudent(Map<Integer, String> students, int studentId) {
        try {
            if (!students.containsKey(studentId)) {
                throw new IllegalArgumentException("Student not found!");
            }

            System.out.println("Student found: ID = " + studentId +
                    ", Name = " + students.get(studentId));

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println();
    }

    public void removeStudent(Map<Integer, String> students, int studentId) {
        try {
            if (!students.containsKey(studentId)) {
                throw new IllegalArgumentException("Student not found!");
            }

            students.remove(studentId);
            System.out.println("Student removed: ID = " + studentId);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println();
    }
    public void findStudentWithHighestId(Map<Integer, String> students) {
        if (students.isEmpty()) {
            System.out.println("No students available.\n");
            return;
        }

        int max = Collections.max(students.keySet());
        System.out.println("Highest ID Student: ID = " + max +
                ", Name = " + students.get(max));
        System.out.println();
    }
    public void findStudentWithLowestId(Map<Integer, String> students) {
        if (students.isEmpty()) {
            System.out.println("No students available.\n");
            return;
        }

        int min = Collections.min(students.keySet());
        System.out.println("Lowest ID Student: ID = " + min +
                ", Name = " + students.get(min));
        System.out.println();
    }
}

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Student> students = Arrays.asList(
                new Student("12345", "Jan", "Kowalski", Arrays.asList(4, 5, 3, 5)),
                new Student("67890", "Anna", "Nowak", Arrays.asList(5, 5, 4, 4)),
                new Student("54321", "Paweł", "Wiśniewski", Arrays.asList(2, 3, 2, 4)),
                new Student("09876", "Katarzyna", "Kowalczyk", Arrays.asList(5, 4, 4, 5))
        );

        // En yüksek ortalamayı bul
        Student best = students.get(0);
        for (Student s : students) {
            if (s.calculateAverage() > best.calculateAverage()) {
                best = s;
            }
        }
        System.out.println("Student with the highest average: " + best.getFirstName() + " " + best.getLastName() + " (" + best.getIndexNumber() + ") - Average: " + best.calculateAverage());

        // Soyisme göre sırala
        List<Student> sorted = new java.util.ArrayList<>(students);
        sorted.sort((a, b) -> a.getLastName().compareTo(b.getLastName()));

        System.out.println("Students sorted by last names:");
        for (Student s : sorted) {
            System.out.println(s.getLastName() + " " + s.getFirstName() + " (" + s.getIndexNumber() + ") - Average: " + s.calculateAverage());
        }
    }
}
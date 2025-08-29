import java.util.ArrayList;

public class StudentList {
    public static void main(String[] args) {
        // 1. Create an ArrayList<String> called students
        ArrayList<String> students = new ArrayList<>();

        // 2. Add at least 3 student names into the list
        students.add("Anna");
        students.add("Brian");
        students.add("Carla");

        // 3. Display the entire list of student names
        System.out.println("Initial list: " + students);

        // 4. Access and print the second student's name from the list
        System.out.println("Second student: " + students.get(1));

        // 5. Update the first student's name to a new one
        students.set(0, "Alice");
        System.out.println("After updating index 0: " + students);

        // 6. Remove the second student's name from the list
        students.remove(1);
        System.out.println("After removing index 1: " + students);

        // 7. Iterate through the list and print all remaining names one by one
        System.out.println("Iterating through final list:");
        for (String student : students) {
            System.out.println("- " + student);
        }
    }
}

import java.util.*;

public class Grades {

    public static void main(String[] args) {

        // a. Create map (Name -> GPA)
        HashMap<String, Double> students = new HashMap<>();

        // b. Add some students
        students.put("Aytaj", 3.7);
        students.put("Ali", 3.2);
        students.put("Nigar", 3.9);
        students.put("Murad", 2.8);
        students.put("Leyla", 3.5);

        // c. Find student(s) with highest GPA
        double maxGpa = Collections.max(students.values());

        System.out.println("Highest GPA: " + maxGpa);
        System.out.println("Student(s) with highest GPA:");

        for (Map.Entry<String, Double> entry : students.entrySet()) {
            if (entry.getValue() == maxGpa) {
                System.out.println(entry.getKey());
            }
        }

        // d. Find average GPA
        double sum = 0;
        for (double gpa : students.values()) {
            sum += gpa;
        }

        double average = sum / students.size();
        System.out.println("Average GPA: " + average);

        // e. Count students below average
        int count = 0;
        for (double gpa : students.values()) {
            if (gpa < average) {
                count++;
            }
        }

        System.out.println("Number of students below average: " + count);
    }
}
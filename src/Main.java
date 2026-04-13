import java.util.*;

class Student {
    private String id;
    private String name;
    private double score;

    public Student(String id, String name, double score) {
        this.id = id.trim();
        this.name = name.trim();
        this.score = score;
    }

    public String getId() { return id; }
    public double getScore() { return score; }

    @Override
    public String toString() {
        return id + " - " + name + " - " + score;
    }
}

public class Main {

    // check duplicate ID
    static boolean isDuplicate(List<Student> list, String id) {
        for (Student s : list) {
            if (s.getId().equals(id)) return true;
        }
        return false;
    }

    // sort by score (descending)
    static void sortByScore(List<Student> list) {
        list.sort((a, b) -> Double.compare(b.getScore(), a.getScore()));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Student> students = new ArrayList<>();

        System.out.print("Number of students: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 1; i <= n; i++) {
            System.out.println("\nStudent #" + i);

            String id;
            do {
                System.out.print("ID: ");
                id = sc.nextLine();
                if (id.isEmpty())
                    System.out.println("ID cannot be empty!");
                else if (isDuplicate(students, id))
                    System.out.println("ID already exists!");
            } while (id.isEmpty() || isDuplicate(students, id));

            String name;
            do {
                System.out.print("Name: ");
                name = sc.nextLine();
                if (name.isEmpty())
                    System.out.println("Name cannot be empty!");
            } while (name.isEmpty());

            double score;
            while (true) {
                try {
                    System.out.print("Score (0-10): ");
                    score = Double.parseDouble(sc.nextLine());
                    if (score >= 0 && score <= 10) break;
                    System.out.println("Score must be between 0 and 10!");
                } catch (Exception e) {
                    System.out.println("Invalid input!");
                }
            }

            students.add(new Student(id, name, score));
        }

        sortByScore(students);

        System.out.println("\n=== Ranking ===");
        students.forEach(System.out::println);
    }
}
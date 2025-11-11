import java.util.*;

class Student {
    String name;
    HashMap<String, Double> marks; // subject -> marks

    public Student(String name) {
        this.name = name;
        this.marks = new HashMap<>();
    }

    public void addMark(String subject, double mark) {
        marks.put(subject, mark);
    }

    public double getAverage() {
        double sum = 0;
        for (double m : marks.values()) {
            sum += m;
        }
        return sum / marks.size();
    }

    public double getHighest() {
        double max = -1;
        for (double m : marks.values()) {
            if (m > max) max = m;
        }
        return max;
    }

    public double getLowest() {
        double min = 101;
        for (double m : marks.values()) {
            if (m < min) min = m;
        }
        return min;
    }
}

public class GradeTracker {

    static final String[] SUBJECTS = {
            "Number System",
            "Decimals",
            "Fractions",
            "LCM & HCF",
            "Ratio and Proportions",
            "Percentage",
            "Mensuration",
            "Time and Work",
            "Time and Distance",
            "Simple and Compound Interest",
            "Profit and Loss",
            "Elementary Algebra",
            "Geometry and Trigonometry",
            "Elementary Statistics"
    };

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter name of student " + (i + 1) + ": ");
            String name = sc.nextLine();

            Student st = new Student(name);

            System.out.println("\nEnter marks for each subject (out of 100):");
            for (String subject : SUBJECTS) {
                System.out.print(subject + ": ");
                double mark = sc.nextDouble();
                st.addMark(subject, mark);
            }
            sc.nextLine();  // clear input

            students.add(st);
        }

        // ========== REPORT SECTION ==========
        System.out.println("\n============== STUDENT REPORT ==============");
        for (Student s : students) {
            System.out.println("\n--------------------------------------------");
            System.out.println("Student Name: " + s.name);
            System.out.println("--------------------------------------------");

            for (String subject : SUBJECTS) {
                System.out.println(subject + ": " + s.marks.get(subject));
            }

            System.out.println("\n📌 Average Marks: " + s.getAverage());
            System.out.println("📌 Highest Marks: " + s.getHighest());
            System.out.println("📌 Lowest Marks : " + s.getLowest());
        }

        System.out.println("\n============== END OF REPORT ==============");
    }
}

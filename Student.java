
import java.util.ArrayList;

public class Student {
    private String name;
    private ArrayList<Subject> subjects;

    public Student(String name) {
        this.name = name;
        this.subjects = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void addSubject(Subject subject) {
        subjects.add(subject);
    }

    public int getNumberOfSubjects() {
        return subjects.size();
    }


    public boolean hasPassedAllSubjects() {
        for (Subject subject : subjects) {
            if (!subject.isPassed()) {
                return false;
            }
        }
        return true;
    }
    public float calculateGPA() {
        if (subjects.isEmpty()) {
            return 0.0f;
        }

        float totalPoints = 0.0f;
        int totalCreditHours = 0;

        for (Subject subject : subjects) {
            totalPoints += getGradePoints(subject.getGrade()) * subject.getCreditHours();
            totalCreditHours += subject.getCreditHours();
        }

        return totalCreditHours == 0 ? 0.0f : totalPoints / totalCreditHours;
    }

   
    public float getGradePoints(String grade) {
            switch (grade) {
                case "A+":
                    return 4.0f;
                case "A":
                    return 3.7f;
                case "A-":
                    return 3.4f;
                case "B+":
                    return 3.2f;
                case "B":
                    return 3.0f;
                case "B-":
                    return 2.8f;
                case "C+":
                    return 2.6f;
                case "C":
                    return 2.4f;
                case "C-":
                    return 2.2f;
                case "D+":
                    return 2.0f;
                case "D":
                    return 1.5f;
                case "D-":
                    return 1f;
                default:
                    return 0.0f; 
            }
        }


    public ArrayList<Subject> getArrangedSubjectsByGrade() {
        String[] order = {"A+", "A", "A-", "B+", "B", "B-", "C+", "C", "C-", "D+", "D", "D-", "F"};

        ArrayList<Subject> arranged = new ArrayList<>();
         for (String g : order) {
            for (Subject subject : subjects) {
                if (subject.getGrade().equals(g)) {
                    arranged.add(subject);
                }
            }
        }
        return arranged;
        }

    


    public ArrayList<Subject> getFailedSubjects() {
        ArrayList<Subject> failed = new ArrayList<>();
        for (Subject subject : subjects) {
            if (!subject.isPassed()) {
                failed.add(subject);
            }
        }
        return failed;
    }

    public void displayAllSubjects() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("SUBJECTS FOR " + name.toUpperCase());
        System.out.println("=".repeat(80));
        for (Subject subject : subjects) {
            System.out.println(subject);
        }
        System.out.println("=".repeat(80));
    }

    
    public void displayArrangedSubjects() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("SUBJECTS ARRANGED BY GRADE (Best to Worst)");
        System.out.println("=".repeat(80));
        ArrayList<Subject> arranged = getArrangedSubjectsByGrade();
        for (Subject subject : arranged) {
            System.out.println(subject);
        }
        System.out.println("=".repeat(80));
    }
}

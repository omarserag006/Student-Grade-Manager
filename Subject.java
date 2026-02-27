public class Subject {
    private String name;
    private int score;
    private int creditHours;
    private String grade;

    public Subject(String name, int score, int creditHours) {
        this.name = name;
        this.score = score;
        this.creditHours = creditHours;
        this.grade = calculateGrade(score);
    }

    private String calculateGrade(int score) {
        if (score >= 96) {
            return "A+";}
        else if (score >= 92) {
            return "A";
        } else if (score >= 88) {
            return "A-";
        } else if (score >= 84) {
            return "B+";
        } else if (score >= 80) {
            return "B";
        } else if (score >= 76) {
            return "B-";
        } else if (score >= 72) {
            return "C+";}
            else if (score >= 68) {
            return "C";}
            else if (score >= 64) {
            return "C-"; }
            else if (score >= 60) {
            return "D+";}
            else if (score >= 56) {
            return "D";}
            else if (score >= 50) {
            return "D-"; }
            else {
            return "F";
        }

        }


    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    public int getCreditHours() {
        return creditHours;
    }

    public String getGrade() {
        return grade;
    }

    public boolean isPassed() {
        return score >= 50;
    }


    @Override
    public String toString() {
        return String.format("%-20s | Score: %3d | Grade: %s | Hours: %d | %s",
                name, score, grade, creditHours, isPassed() ? "PASSED" : "FAILED");
    }
}

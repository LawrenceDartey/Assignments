public class GradeReport {
    public void executeGradeReport(double score){
        if (validateScore(score) == false) {
            System.out.println("Invalid Score");
            return;

        }
        char grade = calculateLetterGrade(score);
        displayPerformanceMessage(grade);
    }

    private boolean validateScore(double score){
        return score >= 0 && score <= 100;
    }
    private char calculateLetterGrade(double score){
        if (score >= 80){
            return 'A';
        }else if (score >= 70){
            return 'B';
        }else if (score >= 60) {
            return 'C';
        }else if (score >= 50) {
            return 'D';
        }else if (score >= 40) {
            return 'E';
        } else {
            return 'F';
        }
    }

    private void displayPerformanceMessage(char grade){
        if (grade=='A'){
            System.out.println("Great job");
        } else if (grade =='B') {
            System.out.println("Good");
        }else if (grade =='C') {
            System.out.println("Average");
        }else if (grade =='D') {
            System.out.println("Below average");
        }else if (grade =='E') {
            System.out.println("Pass");
        }else   {
            System.out.println("You have failed!");
        }
    }
}

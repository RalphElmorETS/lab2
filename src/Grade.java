public class Grade {

    private String departement;
    private int courseNum;
    private float percent;
    private char letter;

    public Grade(String departement, int courseNum, float percent, char letter) {
        this.departement = departement;
        this.courseNum = courseNum;
        this.percent = percent;
        this.letter = letter;
    }

    public String getDepartement() {
        return departement;
    }

    public int getCourseNum() {
        return courseNum;
    }

    public float getPercent() {
        return percent;
    }

    public char getLetter() {
        return letter;
    }



}

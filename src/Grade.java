public class Grade {

    private String department;
    private int courseNum;
    private float percent;
    private char letter;
    private static int INSTANCECOUNT;



    public static final double[] INTERVALE = {
            100,75.0,66.0,57.0,50.0,0.0
    };

    public static final char [] LETTRES = {'A','B','C','D','E'};

    public Grade(String departement, int courseNum) {
        this.department = departement;
        this.courseNum = courseNum;
        this.letter = LETTRES[4];
        this.percent = (float) INTERVALE[5];
        INSTANCECOUNT ++;

    }
    public Grade(String departement, int courseNum, float percent) {
        this.department = departement;
        this.courseNum = courseNum;
        this.percent = percent;
        assignerLettre();
        INSTANCECOUNT ++;
    }
    public Grade(String departement, int courseNum, char letter) {
        this.department = departement;
        this.courseNum = courseNum;
        this.letter = letter;
        assignerPourcentage();
        INSTANCECOUNT ++;
    }

    public void assignerPourcentage(){

        switch(this.letter){
            case 'A':
                this.percent = (float) ((INTERVALE[0] + INTERVALE[1]) /2);
            break;
            case 'B':
                this.percent = (float) ((INTERVALE[1] + INTERVALE[2]) /2);
                break;
            case 'C':
                this.percent = (float) ((INTERVALE[2] + INTERVALE[3]) /2);
                break;
            case 'D':
                this.percent = (float) ((INTERVALE[3] + INTERVALE[4]) /2);
                break;
            case 'E':
                this.percent = (float) ((INTERVALE[4] + INTERVALE[5]) /2);
                break;
            default:
                this.percent = 0;
                break;
        }

    }
    public void assignerLettre(){
        if(this.percent <= INTERVALE[0] && this.percent >=INTERVALE[1]){
            this.letter = LETTRES[0];
        }
        else if(this.percent < INTERVALE[1] && this.percent >=INTERVALE[2]){
            this.letter = LETTRES[1];
        }
        else if(this.percent < INTERVALE[2] && this.percent >=INTERVALE[3]){
            this.letter = LETTRES[2];
        }
        else if(this.percent < INTERVALE[3] && this.percent >=INTERVALE[4]){
            this.letter = LETTRES[3];
        }
        else {
            this.letter = LETTRES[4];;
        }

    }


    public String getDepartment() {
        return department;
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

    public static int getInstanceCount() {
        return INSTANCECOUNT;
    }

    public String convertToString(){
        return this.department+this.courseNum + " " + this.letter + " " + this.percent;
    }

    public static void main(String[] args) {
        Grade[] myGrades = new Grade[] {
                new Grade("LOG", 100, 'A'),
                new Grade("GTI", 121, 68.5f),
                new Grade("LOG", 121),
                new Grade("LOG", 320, 'B'),
                new Grade("MAT", 144, 57.0f),
                new Grade("MAT", 210, 'E'),
                new Grade("MAT", 350, 74.99f)
        };

        for(Grade grade : myGrades){
            System.out.println(grade.convertToString());
        }

    }
}


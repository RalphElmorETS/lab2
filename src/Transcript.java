public class Transcript {

    public static String getReport(Grade[] grades) {
        StringBuilder repFinal = new StringBuilder();
        float moyenne = 0.0f;
        int r = 0;


        for(Grade grade : grades){

            repFinal.append(grade.convertToString());
            moyenne += grade.getPercent();
            repFinal.append("\n");
            r++;

        }

        float mean = 0.0f;
        if (r > 0) {
            mean = moyenne / r;
        }
        repFinal.append("Mean = ").append(mean);

        return  repFinal.toString();
    }

    public static String getReport(Grade[] grades, String department) {
        StringBuilder repFinal = new StringBuilder();
        float moyenne = 0.0f;
        int r = 0;


        for(Grade grade : grades){
            if(grade.getDepartment().equalsIgnoreCase(department)){
                repFinal.append(grade.convertToString());
                moyenne += grade.getPercent();
                repFinal.append("\n");
                r++;
            }
        }

        float mean = 0.0f;
        if (r > 0) {
            mean = moyenne / r;
        }
        repFinal.append("Mean = ").append(mean);

        return  repFinal.toString();
    }
    public static void main(String[] args) {
        /*
        * LOG100 A 87.5
          GTI121 B 68.5
          LOG121 E 0.0
          LOG320 B 70.5
          MAT144 C 57.0
          MAT210 E 25.0
          MAT350 B 74.99
        * */

        Grade[] myGrades = new Grade[] {
                new Grade("LOG", 100, 87.5f),
                new Grade("GTI", 121, 68.5f),
                new Grade("LOG", 121, 0.0f),
                new Grade("LOG", 320, 70.5f),
                new Grade("MAT", 144, 57.0f),
                new Grade("MAT", 210, 25.0f),
                new Grade("MAT", 350, 74.99f)
        };
        System.out.println(getReport(myGrades));
        System.out.println(getReport(myGrades,"LOG"));
        System.out.println(getReport(myGrades,"MAT"));
        System.out.println(Grade.getInstanceCount());
    }
}

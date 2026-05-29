public class PlannerView {

    public void showMessage(String msg) {

        System.out.println(msg);
    }

    public void displayPlan(

        int id,

        String subject,

        int hours,

        String difficulty,

        String examDate,

        String status
    ) {

        System.out.println(
        "\n======================");

        System.out.println(
        "ID : " + id);

        System.out.println(
        "Subject : " + subject);

        System.out.println(
        "Study Hours : " + hours);

        System.out.println(
        "Difficulty : " + difficulty);

        System.out.println(
        "Exam Date : " + examDate);

        System.out.println(
        "Status : " + status);

        System.out.println(
        "======================");
    }
}
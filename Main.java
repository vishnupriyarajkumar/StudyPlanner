import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        PlannerController controller =
        new PlannerController();

        int choice;

        do {

            System.out.println(
            "\n===== STUDY PLANNER =====");

            System.out.println(
            "1. Add Plan");

            System.out.println(
            "2. View Plans");

            System.out.println(
            "3. Update Plan");

            System.out.println(
            "4. Delete Plan");

            System.out.println(
            "5. Exit");

            System.out.print(
            "Enter Choice : ");

            choice = sc.nextInt();

            sc.nextLine();

            switch(choice) {

                case 1:

                    System.out.print(
                    "Enter Subject : ");

                    String subject =
                    sc.nextLine();

                    System.out.print(
                    "Enter Study Hours : ");

                    int hours =
                    sc.nextInt();

                    sc.nextLine();

                    System.out.print(
                    "Enter Difficulty : ");

                    String difficulty =
                    sc.nextLine();

                    System.out.print(
                    "Enter Exam Date (YYYY-MM-DD) : ");

                    String examDate =
                    sc.nextLine();

                    System.out.print(
                    "Enter Status : ");

                    String status =
                    sc.nextLine();

                    PlannerModel model =

                    new PlannerModel(

                        0,
                        subject,
                        hours,
                        difficulty,
                        examDate,
                        status
                    );

                    controller.addPlan(model);

                    break;

                case 2:

                    controller.viewPlans();

                    break;

                case 3:

                

    System.out.print(
    "Enter ID : ");

    int updateId =
    sc.nextInt();

    sc.nextLine();

    System.out.print(
    "Enter New Status : ");

    String newStatus =
    sc.nextLine();

    controller.updatePlan(
    updateId,
    newStatus);

    break;

                case 4:

                    System.out.print(
                    "Enter ID : ");

                    int deleteId =
                    sc.nextInt();

                    controller.deletePlan(
                    deleteId);

                    break;

                case 5:

                    System.out.println(
                    "Exiting Application...");

                    break;

                default:

                    System.out.println(
                    "Invalid Choice");
            }

        } while(choice != 5);

        sc.close();
    }
}
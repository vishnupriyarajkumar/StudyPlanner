import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PlannerController {

    Connection con;

    PlannerView view;

    public PlannerController() {

        con = DBConnection.getConnection();

        view = new PlannerView();
    }

    // CREATE
    public void addPlan(
        PlannerModel model
    ) {

        try {

            String query =

            "insert into planning(subject,study_hours,difficulty,exam_date,status) values(?,?,?,?,?)";

            PreparedStatement ps =
            con.prepareStatement(query);

            ps.setString(1,
            model.getSubject());

            ps.setInt(2,
            model.getStudyHours());

            ps.setString(3,
            model.getDifficulty());

            ps.setString(4,
            model.getExamDate());

            ps.setString(5,
            model.getStatus());

            int rows =
            ps.executeUpdate();

            if(rows > 0) {

                view.showMessage(
                "Plan Added Successfully");
            }
        }

        catch(Exception e) {

            System.out.println(e);
        }
    }

    // READ
    public void viewPlans() {

        try {

            String query =
            "select * from planning";

            PreparedStatement ps =
            con.prepareStatement(query);

            ResultSet rs =
            ps.executeQuery();

            while(rs.next()) {

                view.displayPlan(

                    rs.getInt("id"),

                    rs.getString("subject"),

                    rs.getInt("study_hours"),

                    rs.getString("difficulty"),

                    rs.getString("exam_date"),

                    rs.getString("status")
                );
            }
        }

        catch(Exception e) {

            System.out.println(e);
        }
    }

    // UPDATE
    public void updatePlan(
        int id,
        int newHours
    ) {

        try {

            String query =

            "update planning set study_hours=? where id=?";

            PreparedStatement ps =
            con.prepareStatement(query);

            ps.setInt(1,newHours);

            ps.setInt(2,id);

            int rows =
            ps.executeUpdate();

            if(rows > 0) {

                view.showMessage(
                "Plan Updated Successfully");
            }

            else {

                view.showMessage(
                "ID Not Found");
            }
        }

        catch(Exception e) {

            System.out.println(e);
        }
    }
    // UPDATE STATUS
    public void updatePlan(
    int id,
    String status
) {

    try {

        String query =

        "update planning set status=? where id=?";

        PreparedStatement ps =
        con.prepareStatement(query);

        ps.setString(1, status);

        ps.setInt(2, id);

        int rows =
        ps.executeUpdate();

        if(rows > 0) {

            view.showMessage(
            "Status Updated Successfully");
        }

        else {

            view.showMessage(
            "ID Not Found");
        }
    }

    catch(Exception e) {

        System.out.println(e);
    }
}

    // DELETE
    public void deletePlan(int id) {

        try {

            String query =
            "delete from planning where id=?";

            PreparedStatement ps =
            con.prepareStatement(query);

            ps.setInt(1,id);

            int rows =
            ps.executeUpdate();

            if(rows > 0) {

                view.showMessage(
                "Plan Deleted Successfully");
            }

            else {

                view.showMessage(
                "ID Not Found");
            }
        }

        catch(Exception e) {

            System.out.println(e);
        }
    }
}
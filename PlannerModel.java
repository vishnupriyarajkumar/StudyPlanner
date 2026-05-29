public class PlannerModel {

    private int id;

    private String subject;

    private int studyHours;

    private String difficulty;

    private String examDate;

    private String status;

    public PlannerModel(

        int id,

        String subject,

        int studyHours,

        String difficulty,

        String examDate,

        String status
    ) {

        this.id = id;

        this.subject = subject;

        this.studyHours = studyHours;

        this.difficulty = difficulty;

        this.examDate = examDate;

        this.status = status;
    }

    public int getId() {
        return id;
    }

    public String getSubject() {
        return subject;
    }

    public int getStudyHours() {
        return studyHours;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public String getExamDate() {
        return examDate;
    }

    public String getStatus() {
        return status;
    }
}
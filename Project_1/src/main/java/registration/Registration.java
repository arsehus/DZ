package registration;
import java.util.Set;
public class Registration {
    private int id;
    private String fullName;
    private String email;
    private String studentGroup;
    private String eventTitle;
    public Registration(int id, String fullName, String email, String studentGroup, String eventTitle) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.studentGroup = studentGroup;
        this.eventTitle = eventTitle;
    }
    public int getId() { return id; }
    public String getFullName() { return fullName; }
    public String getEmail() {
        return email;
    }
    public String getStudentGroup() { return studentGroup;}
    public String getEventTitle() {return eventTitle;}
    public boolean ValidName(String fullName) {
        return fullName!= null && fullName.trim().length() >= 3; }
    public boolean ValidEmail(String email) {
        if (email == null) return false;
        int at = email.indexOf("@");
        if (at == -1) return false;
        else return true;
    }
    public boolean ValidStudentGroup(String studentGroup) {
        return studentGroup != null && studentGroup.trim().length() > 0;
    }
    public boolean ValidEvent(String eventTitle) {
        return Set.of("Web design workshop",
                "JavaScript Quiz",
                "IT career talk"
                ).contains(eventTitle);
    }
    @Override
    public String toString() {
        return "Registration{" +
                "id=" + id +
                ", fullName='" + fullName + '\'' +
                ", email='" + email + '\'' +
                ", studentGroup='" + studentGroup + '\'' +
                ", eventTitle='" + eventTitle + '\'' +
                '}';
    }

}
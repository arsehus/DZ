package registration;
import java.util.ArrayList;

public class RegistrationManager{
    private static ArrayList<Registration> registrations = new ArrayList<>();
    public RegistrationManager()
    {}
    ArrayList<Integer> ids = new ArrayList<>();
     private int nextID = 1;
    public String addRegistration(
            String fullName,
            String email,
            String studentGroup,
            String eventTitle){
        Registration r = new Registration(nextID, fullName, email, studentGroup, eventTitle);
        registrations.add(r);
        int createdId = nextID;
        nextID++;
        return "Registration created with id: " + createdId;
    }
    public void displayRegistration(){
        System.out.println(registrations);
        if (registrations.isEmpty()){
            System.out.println("No registrations found");
        }
    }
    public static String searchRegistration(int id){
        for(int i = 0; i < registrations.size(); i++){
            if(registrations.get(i).getId() == id){
                return registrations.get(i).toString();
            }
        }
        return "Not found.";
    }
    public String deleteRegistration(int id) {
        for (int i = 0; i < registrations.size(); i++) {
            if(registrations.get(i).getId() == id){
                registrations.remove(i);
                return "Registration deleted.ID is" + id;
            }
        }
        return "NOT FOUND.";
    }
    public ArrayList<Registration> eventRegistrations(String eventTitle){
        ArrayList<Registration> result = new ArrayList<>();
        for (int i = 0; i < registrations.size(); i++)
        {
            if (registrations.get(i)
                    .getEventTitle()
                    .equalsIgnoreCase(eventTitle))
            {
                result.add(registrations.get(i));
            }
        }
        return result;
    }

}
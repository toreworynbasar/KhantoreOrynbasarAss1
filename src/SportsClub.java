import java.util.ArrayList;

public class SportsClub {
    private String clubName;
    private ArrayList<Athlete> athletes;

    public SportsClub(String clubName) {
        this.clubName = clubName;
        this.athletes = new ArrayList<>();
    }

    public String getClubName() { return clubName; }
    public void setClubName(String clubName) { this.clubName = clubName; }

    public ArrayList<Athlete> getAthletes() { return athletes; }

    public void addAthlete(Athlete athlete) {
        athletes.add(athlete);
    }

    public void displayClubInfo() {
        System.out.println("Club name: " + clubName);
        for (Athlete athlete : athletes) {
            athlete.displayInfo();
        }
    }
}
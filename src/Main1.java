public class Main1 {
    public static void main (String[] args) {
        Sport football = new Sport("Football", 11);
        Sport basketball = new Sport("Voleyball", 6);

        Athlete athlete1 = new Athlete("Ronaldo", 20, football);
        Athlete athlete2 = new Athlete("Nishida", 22, basketball);

        SportsClub club = new SportsClub("Furia");
        club.addAthlete(athlete1);
        club.addAthlete(athlete2);

        club.displayClubInfo();

        if (athlete1.getAge() > athlete2.getAge()) {
            System.out.println(athlete1.getName() + " is older than " + athlete2.getName() );
        } else {
            System.out.println(athlete2.getName() + " is  older than " + athlete1.getName() );
        }
    }
}

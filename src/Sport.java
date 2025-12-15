public class Sport {
    private String name;
    private int playersPerTeam;

    public Sport(String name, int playersPerTeam) {
        this.name = name;
        this.playersPerTeam = playersPerTeam;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getPlayersPerTeam() { return playersPerTeam; }
    public void setPlayersPerTeam(int playersPerTeam) { this.playersPerTeam = playersPerTeam; }
    }
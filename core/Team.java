package core;

import java.util.List;

public class Team {
    private String teamName;
    private List<String> players;
    private int wins = 0;
    private int losses = 0;

    public Team(String teamName, List<String> players) {
        this.teamName = teamName;
        this.players = players;
    }

    public String getTeamName() {
        return teamName;
    }

    public List<String> getPlayers() {
        return players;
    }

    public int getWins() {
        return wins;
    }

    public int getLosses() {
        return losses;
    }

    public void addWin() {
        wins++;
    }

    public void addLoss() {
        losses++;
    }

    @Override
    public String toString() {
        return "Team: " + teamName + "\nPlayers: " + players + "\nWins: " + wins + ", Losses: " + losses;
    }
}

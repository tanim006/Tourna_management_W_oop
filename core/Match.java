package core;

public class Match {
    private Team team1;
    private Team team2;
    private Team winner;
    private String matchId;

    public Match(String matchId, Team team1, Team team2) {
        this.matchId = matchId;
        this.team1 = team1;
        this.team2 = team2;
    }

    public void setWinner(Team winner) {
        this.winner = winner;
        if (winner.equals(team1)) {
            team1.addWin();
            team2.addLoss();
        } else if (winner.equals(team2)) {
            team2.addWin();
            team1.addLoss();
        }
    }

    public Team getWinner() {
        return winner;
    }

    public String getMatchId() {
        return matchId;
    }

    public Team getTeam1() {
        return team1;
    }

    public Team getTeam2() {
        return team2;
    }

    @Override
    public String toString() {
        return "Match ID: " + matchId + "\n" +
               "Team 1: " + team1.getTeamName() + "\n" +
               "Team 2: " + team2.getTeamName() + "\n" +
               "Winner: " + (winner != null ? winner.getTeamName() : "Not decided yet");
    }
}

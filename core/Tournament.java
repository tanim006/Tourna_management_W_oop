package core;

import java.util.ArrayList;
import java.util.List;

public abstract class Tournament {
    private String name;
    protected List<Team> teams = new ArrayList<>();
    protected List<Match> matches = new ArrayList<>();

    public Tournament(String name) {
        this.name = name;
    }

    public void registerTeam(Team team) {
        teams.add(team);
        System.out.println("✅ Team '" + team.getTeamName() + "' registered successfully.");
    }

    public void showAllTeams() {
        System.out.println("=== Registered Teams in " + name + " ===");
        if (teams.isEmpty()) {
            System.out.println("No teams registered yet.");
        } else {
            for (Team team : teams) {
                System.out.println(team);
                System.out.println("----------------------");
            }
        }
    }

    public void createMatch(String matchId, Team team1, Team team2) {
        Match match = new Match(matchId, team1, team2);
        matches.add(match);
        System.out.println("✅ Match created: " + matchId);
    }

    public void setMatchWinner(String matchId, Team winner) {
        for (Match match : matches) {
            if (match.getMatchId().equals(matchId)) {
                match.setWinner(winner);
                System.out.println("🏆 Winner set for match " + matchId + ": " + winner.getTeamName());
                return;
            }
        }
        System.out.println("❌ Match ID not found.");
    }

    public void showAllMatches() {
        if (matches.isEmpty()) {
            System.out.println("No matches have been created yet.");
            return;
        }
        System.out.println("=== Matches ===");
        for (Match match : matches) {
            System.out.println(match);
            System.out.println("----------------------");
        }
    }

    public void showLeaderboard() {
        System.out.println("=== Leaderboard ===");
        if (teams.isEmpty()) {
            System.out.println("No teams available.");
            return;
        }

        // Sort by wins (descending)
        teams.stream()
            .sorted((a, b) -> Integer.compare(b.getWins(), a.getWins()))
            .forEach(team -> System.out.println(team.getTeamName() + " → Wins: " + team.getWins() + ", Losses: " + team.getLosses()));
    }

    public List<Team> getTeams() {
        return teams;
    }

    public String getName() {
        return name;
    }
}

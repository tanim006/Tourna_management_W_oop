import core.*;

import java.util.*;

public class TournamentManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Tournament tournament = new FootballTournament("Inter-University Football Cup");
        boolean running = true;

        while (running) {
            System.out.println("\n==== Tournament Menu ====");
            System.out.println("1. Register a Team");
            System.out.println("2. View All Teams");
            System.out.println("3. Create a Match");
            System.out.println("4. Set Match Result");
            System.out.println("5. View All Matches");
            System.out.println("6. View Leaderboard");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter team name: ");
                    String teamName = sc.nextLine();
List<String> players = new ArrayList<>();
System.out.println("Enter player names (minimum 3):");

while (true) {
    System.out.print("Player " + (players.size() + 1) + ": ");
    String name = sc.nextLine();
    players.add(name);

    if (players.size() >= 3) {
        System.out.print("Add another player? (y/n): ");
        String more = sc.nextLine();
        if (more.equalsIgnoreCase("n")) break;
    }
}

try {
    if (players.size() < 3 || players.size() > 5) {
        throw new exceptions.InvalidTeamSizeException("Team must have 3 to 5 players.");
    }
    Team newTeam = new Team(teamName, players);
    tournament.registerTeam(newTeam);
} catch (exceptions.InvalidTeamSizeException e) {
    System.out.println("❌ Error: " + e.getMessage());
}

                    break;

                case 2:
                    tournament.showAllTeams();
                    break;

                case 3:
                    System.out.print("Enter match ID: ");
                    String matchId = sc.nextLine();

                    System.out.println("Available teams:");
                    List<Team> teams = tournament.getTeams();
                    for (int i = 0; i < teams.size(); i++) {
                        System.out.println((i + 1) + ". " + teams.get(i).getTeamName());
                    }

                    if (teams.size() < 2) {
                        System.out.println("❌ Not enough teams to create a match.");
                        break;
                    }

                    System.out.print("Choose team 1 (number): ");
                    int t1Index = sc.nextInt() - 1;
                    System.out.print("Choose team 2 (number): ");
                    int t2Index = sc.nextInt() - 1;
                    sc.nextLine(); // consume newline

                    if (t1Index == t2Index || t1Index < 0 || t2Index < 0 || t1Index >= teams.size() || t2Index >= teams.size()) {
                        System.out.println("❌ Invalid selection.");
                        break;
                    }

                    tournament.createMatch(matchId, teams.get(t1Index), teams.get(t2Index));
                    utils.MatchThread matchThread = new utils.MatchThread(matchId);
                    matchThread.start();

                    break;

                case 4:
                    System.out.print("Enter match ID to set winner: ");
                    String mId = sc.nextLine();

                    System.out.println("Choose winner team:");
                    teams = tournament.getTeams();
                    for (int i = 0; i < teams.size(); i++) {
                        System.out.println((i + 1) + ". " + teams.get(i).getTeamName());
                    }

                    int winnerIndex = sc.nextInt() - 1;
                    sc.nextLine(); // consume newline

                    if (winnerIndex < 0 || winnerIndex >= teams.size()) {
                        System.out.println("❌ Invalid team.");
                        break;
                    }

                    tournament.setMatchWinner(mId, teams.get(winnerIndex));
                    break;

                case 5:
                    tournament.showAllMatches();
                    break;

                case 6:
                    tournament.showLeaderboard();
                    break;

                case 7:
                    running = false;
                    System.out.println("Exiting tournament system...");
                    break;

                default:
                    System.out.println("❌ Invalid choice.");
            }
        }
    }
}

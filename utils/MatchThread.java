package utils;

public class MatchThread extends Thread {
    private String matchId;

    public MatchThread(String matchId) {
        this.matchId = matchId;
    }

    @Override
    public void run() {
        System.out.println("⚽ Match " + matchId + " is starting...");
        try {
            Thread.sleep(2000); // simulate match duration
        } catch (InterruptedException e) {
            System.out.println("Match interrupted!");
        }
        System.out.println("🏁 Match " + matchId + " has ended!");
    }
}

import java.util.*;

public class FixtureGenerator {
    private List<String> teams;

    public FixtureGenerator(List<String> teams) {
        this.teams = new ArrayList<>(teams);
        if (this.teams.size() % 2 != 0) {
            this.teams.add("Bay");
        }
    }

    public void generateFixture() {
        Collections.shuffle(teams); // Rastgele karıştırma
        int numTeams = teams.size();
        int numRounds = (numTeams - 1) * 2; // çift devreli
        int halfSize = numTeams / 2;

        List<String> teamList = new ArrayList<>(teams);
        List<List<Match>> allRounds = new ArrayList<>();

        // İlk devre
        for (int round = 0; round < numTeams - 1; round++) {
            List<Match> matches = new ArrayList<>();
            for (int i = 0; i < halfSize; i++) {
                String home = teamList.get(i);
                String away = teamList.get(numTeams - 1 - i);
                if (!home.equals("Bay") && !away.equals("Bay")) {
                    matches.add(new Match(home, away));
                } else {
                    matches.add(new Match(home, away)); // Bay gösterimi için yine de ekle
                }
            }
            allRounds.add(matches);

            // Round-robin algoritması (takımları döndür)
            teamList.add(1, teamList.remove(teamList.size() - 1));
        }

        // 2. devre (ev-deplasman yer değiştirerek)
        int originalSize = allRounds.size();
        for (int i = 0; i < originalSize; i++) {
            List<Match> firstHalf = allRounds.get(i);
            List<Match> secondHalf = new ArrayList<>();
            for (Match m : firstHalf) {
                secondHalf.add(new Match(m.away, m.home)); // ters eşleşme
            }
            allRounds.add(secondHalf);
        }

        // Yazdırma
        for (int i = 0; i < allRounds.size(); i++) {
            System.out.println("Round " + (i + 1));
            for (Match m : allRounds.get(i)) {
                System.out.println(m);
            }
            System.out.println();
        }
    }

    static class Match {
        String home;
        String away;

        public Match(String home, String away) {
            this.home = home;
            this.away = away;
        }

        @Override
        public String toString() {
            if (home.equals("Bay"))
                return away + " (Bay)";
            else if (away.equals("Bay"))
                return home + " (Bay)";
            return home + " vs " + away;
        }
    }

    // Test
    public static void main(String[] args) {
        List<String> teams = Arrays.asList(
                "Galatasaray", "Fenerbahçe", "Beşiktaş",
                "Trabzonspor", "Başakşehir", "Bursaspor"
        );

        FixtureGenerator generator = new FixtureGenerator(teams);
        generator.generateFixture();
    }
}

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<ScoutingEntry> scoutingEntries = new ArrayList<ScoutingEntry>();

        // since InvalidScoutingDataException is checked i am required to add this try-catch
        try {
            scoutingEntries.add(new PitScoutingEntry(8584, "Matt", "2002-06-27", "swerve", 9000, false));
            scoutingEntries.add(new MatchScoutingEntry(6014, "T³", "2037-06-07 19:59", 22752, MatchPhase.TELEOP, 0));
            scoutingEntries.add(new MatchScoutingEntry(5665, "Kratos", "2095-09-11 10:03", 6435, MatchPhase.AUTONOMOUS, 67485));
        } catch (InvalidScoutingDataException e) {
            // this will never run so we're good
            throw new RuntimeException(e);
        }

        for (int i = 0; i < scoutingEntries.size(); i++) {
            System.out.printf("--- Scout #%d ---%n", i+1);
            System.out.println(scoutingEntries.get(i).getSummaryHeader());
            System.out.println(scoutingEntries.get(i).getDetails());

            // always true but the requirements tell me I should do it regardless
            // I always obey my masters
            if (scoutingEntries.get(i) instanceof Exportable) {
                System.out.printf("CSV: %s%n%n", ((Exportable) scoutingEntries.get(i)).toCsvRow());
            }
        }

        // try creating an invalid match scout
        try {
            MatchScoutingEntry exceptionCheckScout = new MatchScoutingEntry(1945, "purnaldo", "1654-08-26", 1, MatchPhase.ENDGAME, -1);
        } catch (InvalidScoutingDataException e) {
            System.out.printf("[ERROR]: %s", e.getMessage());
        }
    }
}

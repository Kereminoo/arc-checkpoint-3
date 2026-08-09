enum MatchPhase {
    AUTONOMOUS,
    TELEOP,
    ENDGAME
}

interface Exportable {
    String toCsvRow();

    default String toCsvRowWithHeader(String header) {
        return header + "\n" + toCsvRow();
    }
}

abstract class ScoutingEntry {
    protected int teamNumber;
    protected String scoutName;
    protected String timestamp;

    public ScoutingEntry(int teamNumber, String scoutName, String timestamp) {
        this.teamNumber = teamNumber;
        this.scoutName = scoutName;
        this.timestamp = timestamp;
    }

    public String getSummaryHeader() {
        return String.format("Team %d — scouted by %s @ %s", teamNumber, scoutName, timestamp);
    }

    public abstract String getDetails();
}

class PitScoutingEntry extends ScoutingEntry implements Exportable {
    private String drivetrainType;
    private double weightLbs;
    private boolean hasAutonomous;

    public PitScoutingEntry(int teamNumber, String scoutName, String timestamp, String drivetrainType, double weightLbs, boolean hasAutonomous) {
        super(teamNumber, scoutName, timestamp);
        this.drivetrainType = drivetrainType;
        this.weightLbs = weightLbs;
        this.hasAutonomous = hasAutonomous;
    }

    @Override
    public String getDetails() {
        return String.format("Scout Type: Pit Scout, Drivetrain Type: %s, Weight (lb): %.2f, Has Autonomous: %b",
                drivetrainType, weightLbs, hasAutonomous);
    }

    @Override
    public String toCsvRow() {
        return String.join(",",
                String.valueOf(teamNumber),
                scoutName,
                timestamp,
                "pit",
                drivetrainType,
                String.valueOf(weightLbs),
                String.valueOf(hasAutonomous));
    }
}

class MatchScoutingEntry extends ScoutingEntry implements Exportable {
    private int matchNumber;
    private MatchPhase strongestPhase;
    private int pointsContributed;

    public MatchScoutingEntry(int teamNumber, String scoutName, String timestamp, int matchNumber, MatchPhase strongestPhase, int pointsContributed) throws InvalidScoutingDataException{
        super(teamNumber, scoutName, timestamp);
        this.matchNumber = matchNumber;
        this.strongestPhase = strongestPhase;
        this.pointsContributed = pointsContributed;

        if (pointsContributed < 0) {
            throw new InvalidScoutingDataException("Points contributed cannot be negative!");
        }
    }

    @Override
    public String getDetails() {
        return String.format("Scout Type: Match Scout, Match Number: %d, Strongest Phase: %s, Points Contributed: %d",
                matchNumber, strongestPhase, pointsContributed);
    }

    @Override
    public String toCsvRow() {
        return String.join(",",
                String.valueOf(teamNumber),
                scoutName,
                timestamp,
                "match",
                String.valueOf(matchNumber),
                String.valueOf(strongestPhase),
                String.valueOf(pointsContributed));
    }
}

class InvalidScoutingDataException extends Exception {
    public InvalidScoutingDataException(String message) {
        super(message);
    }
}
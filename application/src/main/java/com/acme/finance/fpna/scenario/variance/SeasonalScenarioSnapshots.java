package com.acme.finance.fpna.scenario.variance;

public final class SeasonalScenarioSnapshots {
    private SeasonalScenarioSnapshots() {}

    /** Starts a seasonal scenario snapshot in status created. */
    public static SeasonalScenarioSnapshot newSeasonalScenarioSnapshot(String code, String name) {
        return new SeasonalScenarioSnapshot(
                code,
                name,
                0,
                0.0,
                0,
                "",
                0.0,
                0.0,
                "",
                SeasonalScenarioSnapshotStatus.CREATED);
    }
}

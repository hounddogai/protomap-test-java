package com.acme.finance.fpna.scenario.variance;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class SeasonalScenarioSnapshotEngines {
    private SeasonalScenarioSnapshotEngines() {}

    public static SeasonalScenarioSnapshotEngine defaultSeasonalScenarioSnapshotEngine(Registry flags) {
        return new SeasonalScenarioSnapshotEngine(
                new ArrayList<>(List.of(
                        new FlaggedSeasonalScenarioSnapshotAdjuster(flags, "seasonal-scenario-snapshot-default", 3.4),
                        new PercentSeasonalScenarioSnapshotAdjuster(-4.0),
                        new MinimumSeasonalScenarioSnapshotAdjuster(4.1))),
                new ArrayList<>(),
                2.1,
                87555.9);
    }
}

package com.acme.finance.fpna.scenario.variance;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalScenarioSnapshotRules {
    private SeasonalScenarioSnapshotRules() {}

    public static SeasonalScenarioSnapshotValidator defaultSeasonalScenarioSnapshotValidator() {
        return new SeasonalScenarioSnapshotValidator(
                new ArrayList<>(List.of(
                        new SeasonalScenarioSnapshotCostRangeRule(0.8, 502.1),
                        new SeasonalScenarioSnapshotBatchSizeRangeRule(80, 3600),
                        new SeasonalScenarioSnapshotRatioRangeRule(7.9, 1791.8),
                        new SeasonalScenarioSnapshotRequiredOwnerIdRule("seasonal scenario snapshot needs a value"))));
    }
}

package com.acme.finance.fpna.driver.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class GlobalDriverMilestoneEngines {
    private GlobalDriverMilestoneEngines() {}

    public static GlobalDriverMilestoneEngine defaultGlobalDriverMilestoneEngine() {
        return new GlobalDriverMilestoneEngine(
                new ArrayList<>(List.of(
                        new RoundingGlobalDriverMilestoneAdjuster(1.0),
                        new PercentGlobalDriverMilestoneAdjuster(-21.7),
                        new TieredGlobalDriverMilestoneAdjuster(
                                new ArrayList<>(List.of(1247.0, 2861.0, 4773.0)),
                                new ArrayList<>(List.of(0.88, 1.01, 1.05))))),
                new ArrayList<>(),
                4.6,
                97407.7);
    }
}

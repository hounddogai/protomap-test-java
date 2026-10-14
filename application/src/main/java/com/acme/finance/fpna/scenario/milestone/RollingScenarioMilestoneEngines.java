package com.acme.finance.fpna.scenario.milestone;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RollingScenarioMilestoneEngines {
    private RollingScenarioMilestoneEngines() {}

    public static RollingScenarioMilestoneEngine defaultRollingScenarioMilestoneEngine(Registry flags) {
        return new RollingScenarioMilestoneEngine(
                new ArrayList<>(List.of(
                        new MinimumRollingScenarioMilestoneAdjuster(25.5),
                        new PercentRollingScenarioMilestoneAdjuster(-6.8),
                        new RollingScenarioMilestoneBudgetOffsetAdjuster(1.31),
                        new FlaggedRollingScenarioMilestoneAdjuster(flags, "rolling-scenario-milestone-batched", 5.0),
                        new TieredRollingScenarioMilestoneAdjuster(
                                new ArrayList<>(List.of(918.0, 3448.0, 5438.0, 6826.0)),
                                new ArrayList<>(List.of(1.09, 1.06, 0.85, 1.08))))),
                new ArrayList<>(),
                2.6,
                68822.8);
    }
}

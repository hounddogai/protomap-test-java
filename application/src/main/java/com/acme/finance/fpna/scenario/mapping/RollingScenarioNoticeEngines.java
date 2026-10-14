package com.acme.finance.fpna.scenario.mapping;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RollingScenarioNoticeEngines {
    private RollingScenarioNoticeEngines() {}

    public static RollingScenarioNoticeEngine defaultRollingScenarioNoticeEngine(Registry flags) {
        return new RollingScenarioNoticeEngine(
                new ArrayList<>(List.of(
                        new PercentRollingScenarioNoticeAdjuster(-15.3),
                        new RoundingRollingScenarioNoticeAdjuster(0.25),
                        new FlaggedRollingScenarioNoticeAdjuster(flags, "rolling-scenario-notice-scheduled", 6.9),
                        new MinimumRollingScenarioNoticeAdjuster(37.6),
                        new CapRollingScenarioNoticeAdjuster(30055.0),
                        new TieredRollingScenarioNoticeAdjuster(
                                new ArrayList<>(List.of(1293.0, 3693.0, 6251.0)),
                                new ArrayList<>(List.of(1.04, 0.87, 1.0))))),
                new ArrayList<>(),
                0.5,
                7915.5);
    }
}

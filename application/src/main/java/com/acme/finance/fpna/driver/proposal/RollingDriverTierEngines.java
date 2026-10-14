package com.acme.finance.fpna.driver.proposal;

import java.util.ArrayList;
import java.util.List;

public final class RollingDriverTierEngines {
    private RollingDriverTierEngines() {}

    public static RollingDriverTierEngine defaultRollingDriverTierEngine() {
        return new RollingDriverTierEngine(
                new ArrayList<>(List.of(
                        new RoundingRollingDriverTierAdjuster(5.0),
                        new PercentRollingDriverTierAdjuster(16.3),
                        new MinimumRollingDriverTierAdjuster(30.9))),
                new ArrayList<>(),
                4.7,
                55435.8);
    }
}

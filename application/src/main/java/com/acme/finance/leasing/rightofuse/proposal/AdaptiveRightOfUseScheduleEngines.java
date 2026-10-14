package com.acme.finance.leasing.rightofuse.proposal;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveRightOfUseScheduleEngines {
    private AdaptiveRightOfUseScheduleEngines() {}

    public static AdaptiveRightOfUseScheduleEngine defaultAdaptiveRightOfUseScheduleEngine() {
        return new AdaptiveRightOfUseScheduleEngine(
                new ArrayList<>(List.of(
                        new CapAdaptiveRightOfUseScheduleAdjuster(49089.0),
                        new TieredAdaptiveRightOfUseScheduleAdjuster(
                                new ArrayList<>(List.of(5846.0, 9454.0)),
                                new ArrayList<>(List.of(0.99, 1.18))),
                        new MinimumAdaptiveRightOfUseScheduleAdjuster(18.4),
                        new PercentAdaptiveRightOfUseScheduleAdjuster(-24.6))),
                new ArrayList<>(),
                2.0,
                59149.4);
    }
}

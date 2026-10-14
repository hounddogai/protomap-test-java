package com.acme.finance.closeops.periodclose.tier;

import java.util.ArrayList;
import java.util.List;

public final class ManualPeriodCloseTierEngines {
    private ManualPeriodCloseTierEngines() {}

    public static ManualPeriodCloseTierEngine defaultManualPeriodCloseTierEngine() {
        return new ManualPeriodCloseTierEngine(
                new ArrayList<>(List.of(
                        new CapManualPeriodCloseTierAdjuster(2994.0),
                        new TieredManualPeriodCloseTierAdjuster(
                                new ArrayList<>(List.of(2094.0, 7989.0, 8438.0)),
                                new ArrayList<>(List.of(1.19, 1.17, 1.08))),
                        new RoundingManualPeriodCloseTierAdjuster(0.25),
                        new PercentManualPeriodCloseTierAdjuster(20.4),
                        new ManualPeriodCloseTierWindowDaysOffsetAdjuster(1.36),
                        new MinimumManualPeriodCloseTierAdjuster(28.8))),
                new ArrayList<>(),
                4.5,
                51148.3);
    }
}

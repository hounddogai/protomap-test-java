package com.acme.finance.closeops.periodclose.closeestimate;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalPeriodCloseBatchEngines {
    private SeasonalPeriodCloseBatchEngines() {}

    public static SeasonalPeriodCloseBatchEngine defaultSeasonalPeriodCloseBatchEngine() {
        return new SeasonalPeriodCloseBatchEngine(
                new ArrayList<>(List.of(
                        new MinimumSeasonalPeriodCloseBatchAdjuster(45.6),
                        new SeasonalPeriodCloseBatchCeilingOffsetAdjuster(0.3),
                        new PercentSeasonalPeriodCloseBatchAdjuster(21.8),
                        new CapSeasonalPeriodCloseBatchAdjuster(29544.0))),
                new ArrayList<>(),
                3.1,
                69763.5);
    }
}

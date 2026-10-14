package com.acme.finance.closeops.periodclose.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseMetricEngines {
    private PeriodCloseMetricEngines() {}

    public static PeriodCloseMetricEngine defaultPeriodCloseMetricEngine() {
        return new PeriodCloseMetricEngine(
                new ArrayList<>(List.of(
                        new TieredPeriodCloseMetricAdjuster(
                                new ArrayList<>(List.of(2293.0, 2593.0, 7265.0, 8337.0)),
                                new ArrayList<>(List.of(1.11, 0.88, 1.02, 1.03))),
                        new PeriodCloseMetricRatioOffsetAdjuster(0.74),
                        new MinimumPeriodCloseMetricAdjuster(44.3))),
                new ArrayList<>(),
                4.9,
                66884.6);
    }
}

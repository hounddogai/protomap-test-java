package com.acme.finance.spendctl.spendlimit.estimate;

import java.util.ArrayList;
import java.util.List;

public final class SpendLimitMetricEngines {
    private SpendLimitMetricEngines() {}

    public static SpendLimitMetricEngine defaultSpendLimitMetricEngine() {
        return new SpendLimitMetricEngine(
                new ArrayList<>(List.of(
                        new CapSpendLimitMetricAdjuster(7673.0),
                        new TieredSpendLimitMetricAdjuster(
                                new ArrayList<>(List.of(7634.0, 9766.0)),
                                new ArrayList<>(List.of(0.93, 1.07))),
                        new SpendLimitMetricMarginOffsetAdjuster(0.93),
                        new RoundingSpendLimitMetricAdjuster(0.05),
                        new MinimumSpendLimitMetricAdjuster(12.8))),
                new ArrayList<>(),
                4.0,
                5491.0);
    }
}

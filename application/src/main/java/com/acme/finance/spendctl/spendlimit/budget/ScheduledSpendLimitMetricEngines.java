package com.acme.finance.spendctl.spendlimit.budget;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledSpendLimitMetricEngines {
    private ScheduledSpendLimitMetricEngines() {}

    public static ScheduledSpendLimitMetricEngine defaultScheduledSpendLimitMetricEngine() {
        return new ScheduledSpendLimitMetricEngine(
                new ArrayList<>(List.of(
                        new TieredScheduledSpendLimitMetricAdjuster(
                                new ArrayList<>(List.of(190.0, 1077.0, 2147.0, 7577.0)),
                                new ArrayList<>(List.of(0.99, 1.03, 0.84, 0.9))),
                        new MinimumScheduledSpendLimitMetricAdjuster(1.4),
                        new PercentScheduledSpendLimitMetricAdjuster(-11.1))),
                new ArrayList<>(),
                0.9,
                88333.4);
    }
}

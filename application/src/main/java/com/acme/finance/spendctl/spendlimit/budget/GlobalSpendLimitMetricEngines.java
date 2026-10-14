package com.acme.finance.spendctl.spendlimit.budget;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class GlobalSpendLimitMetricEngines {
    private GlobalSpendLimitMetricEngines() {}

    public static GlobalSpendLimitMetricEngine defaultGlobalSpendLimitMetricEngine(Registry flags) {
        return new GlobalSpendLimitMetricEngine(
                new ArrayList<>(List.of(
                        new PercentGlobalSpendLimitMetricAdjuster(20.1),
                        new GlobalSpendLimitMetricRevisionOffsetAdjuster(1.59),
                        new TieredGlobalSpendLimitMetricAdjuster(
                                new ArrayList<>(List.of(393.0, 4589.0, 8912.0)),
                                new ArrayList<>(List.of(0.97, 0.86, 0.84))),
                        new RoundingGlobalSpendLimitMetricAdjuster(1.0),
                        new FlaggedGlobalSpendLimitMetricAdjuster(flags, "global-spend-limit-metric-batched", 2.6))),
                new ArrayList<>(),
                4.6,
                22284.2);
    }
}

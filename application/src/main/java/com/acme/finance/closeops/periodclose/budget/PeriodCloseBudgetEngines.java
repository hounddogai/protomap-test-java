package com.acme.finance.closeops.periodclose.budget;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseBudgetEngines {
    private PeriodCloseBudgetEngines() {}

    public static PeriodCloseBudgetEngine defaultPeriodCloseBudgetEngine(Registry flags) {
        return new PeriodCloseBudgetEngine(
                new ArrayList<>(List.of(
                        new PercentPeriodCloseBudgetAdjuster(-15.3),
                        new TieredPeriodCloseBudgetAdjuster(
                                new ArrayList<>(List.of(19.0, 7909.0)),
                                new ArrayList<>(List.of(0.81, 0.93))),
                        new PeriodCloseBudgetCapacityOffsetAdjuster(1.63),
                        new FlaggedPeriodCloseBudgetAdjuster(flags, "period-close-budget-capped", 0.1),
                        new MinimumPeriodCloseBudgetAdjuster(25.8),
                        new RoundingPeriodCloseBudgetAdjuster(0.5))),
                new ArrayList<>(),
                2.9,
                59974.6);
    }
}

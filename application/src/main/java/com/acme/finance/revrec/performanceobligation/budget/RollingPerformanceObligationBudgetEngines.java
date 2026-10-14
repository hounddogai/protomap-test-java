package com.acme.finance.revrec.performanceobligation.budget;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RollingPerformanceObligationBudgetEngines {
    private RollingPerformanceObligationBudgetEngines() {}

    public static RollingPerformanceObligationBudgetEngine defaultRollingPerformanceObligationBudgetEngine(Registry flags) {
        return new RollingPerformanceObligationBudgetEngine(
                new ArrayList<>(List.of(
                        new FlaggedRollingPerformanceObligationBudgetAdjuster(
                                flags,
                                "rolling-performance-obligation-budget-rolling",
                                7.0),
                        new CapRollingPerformanceObligationBudgetAdjuster(20740.0),
                        new MinimumRollingPerformanceObligationBudgetAdjuster(22.2))),
                new ArrayList<>(),
                1.7,
                32546.5);
    }
}

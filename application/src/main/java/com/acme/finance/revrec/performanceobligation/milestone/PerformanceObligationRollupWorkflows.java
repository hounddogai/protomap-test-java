package com.acme.finance.revrec.performanceobligation.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PerformanceObligationRollupWorkflows {
    private PerformanceObligationRollupWorkflows() {}

    public static PerformanceObligationRollupManager newPerformanceObligationRollupManager(PerformanceObligationRollupStore store, Clock clock) {
        return new PerformanceObligationRollupManager(
                store,
                PerformanceObligationRollupRules.defaultPerformanceObligationRollupValidator(),
                clock,
                new ArrayList<>());
    }
}

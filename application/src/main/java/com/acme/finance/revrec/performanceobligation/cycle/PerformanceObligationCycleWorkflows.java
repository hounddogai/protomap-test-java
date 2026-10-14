package com.acme.finance.revrec.performanceobligation.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PerformanceObligationCycleWorkflows {
    private PerformanceObligationCycleWorkflows() {}

    public static PerformanceObligationCycleManager newPerformanceObligationCycleManager(PerformanceObligationCycleStore store, Clock clock) {
        return new PerformanceObligationCycleManager(
                store,
                PerformanceObligationCycleRules.defaultPerformanceObligationCycleValidator(),
                clock,
                new ArrayList<>());
    }
}

package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FallbackPerformanceObligationGroupWorkflows {
    private FallbackPerformanceObligationGroupWorkflows() {}

    public static FallbackPerformanceObligationGroupCoordinator newFallbackPerformanceObligationGroupCoordinator(FallbackPerformanceObligationGroupStore store, Clock clock) {
        return new FallbackPerformanceObligationGroupCoordinator(
                store,
                FallbackPerformanceObligationGroupRules.defaultFallbackPerformanceObligationGroupValidator(),
                clock,
                new ArrayList<>(),
                FallbackPerformanceObligationGroupEngines.defaultFallbackPerformanceObligationGroupEngine());
    }
}

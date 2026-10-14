package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TieredPerformanceObligationExceptionWorkflows {
    private TieredPerformanceObligationExceptionWorkflows() {}

    public static TieredPerformanceObligationExceptionCoordinator newTieredPerformanceObligationExceptionCoordinator(TieredPerformanceObligationExceptionStore store, Clock clock) {
        return new TieredPerformanceObligationExceptionCoordinator(
                store,
                TieredPerformanceObligationExceptionRules.defaultTieredPerformanceObligationExceptionValidator(),
                clock,
                new ArrayList<>(),
                TieredPerformanceObligationExceptionEngines.defaultTieredPerformanceObligationExceptionEngine());
    }
}

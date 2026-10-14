package com.acme.finance.revrec.performanceobligation.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PerformanceObligationBundleWorkflows {
    private PerformanceObligationBundleWorkflows() {}

    public static PerformanceObligationBundleService newPerformanceObligationBundleService(PerformanceObligationBundleStore store, Clock clock) {
        return new PerformanceObligationBundleService(
                store,
                PerformanceObligationBundleRules.defaultPerformanceObligationBundleValidator(),
                clock,
                new ArrayList<>());
    }
}

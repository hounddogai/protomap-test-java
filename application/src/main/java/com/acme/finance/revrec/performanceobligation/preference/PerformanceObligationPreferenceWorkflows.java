package com.acme.finance.revrec.performanceobligation.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PerformanceObligationPreferenceWorkflows {
    private PerformanceObligationPreferenceWorkflows() {}

    public static PerformanceObligationPreferenceCoordinator newPerformanceObligationPreferenceCoordinator(PerformanceObligationPreferenceStore store, Clock clock) {
        return new PerformanceObligationPreferenceCoordinator(
                store,
                PerformanceObligationPreferenceRules.defaultPerformanceObligationPreferenceValidator(),
                clock,
                new ArrayList<>(),
                PerformanceObligationPreferenceEngines.defaultPerformanceObligationPreferenceEngine());
    }
}

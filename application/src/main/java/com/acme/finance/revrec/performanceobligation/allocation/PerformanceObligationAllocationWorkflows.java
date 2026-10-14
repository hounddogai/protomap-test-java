package com.acme.finance.revrec.performanceobligation.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PerformanceObligationAllocationWorkflows {
    private PerformanceObligationAllocationWorkflows() {}

    public static PerformanceObligationAllocationManager newPerformanceObligationAllocationManager(PerformanceObligationAllocationStore store, Clock clock) {
        return new PerformanceObligationAllocationManager(
                store,
                PerformanceObligationAllocationRules.defaultPerformanceObligationAllocationValidator(),
                clock,
                new ArrayList<>());
    }
}

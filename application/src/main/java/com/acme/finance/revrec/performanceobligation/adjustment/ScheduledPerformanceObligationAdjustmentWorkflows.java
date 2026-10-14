package com.acme.finance.revrec.performanceobligation.adjustment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ScheduledPerformanceObligationAdjustmentWorkflows {
    private ScheduledPerformanceObligationAdjustmentWorkflows() {}

    public static ScheduledPerformanceObligationAdjustmentCoordinator newScheduledPerformanceObligationAdjustmentCoordinator(ScheduledPerformanceObligationAdjustmentStore store, Clock clock, Registry flags) {
        return new ScheduledPerformanceObligationAdjustmentCoordinator(
                store,
                ScheduledPerformanceObligationAdjustmentRules.defaultScheduledPerformanceObligationAdjustmentValidator(),
                clock,
                new ArrayList<>(),
                ScheduledPerformanceObligationAdjustmentEngines.defaultScheduledPerformanceObligationAdjustmentEngine(
                        flags));
    }
}

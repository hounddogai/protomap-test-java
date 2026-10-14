package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BatchedPerformanceObligationTargetWorkflows {
    private BatchedPerformanceObligationTargetWorkflows() {}

    public static BatchedPerformanceObligationTargetDesk newBatchedPerformanceObligationTargetDesk(BatchedPerformanceObligationTargetStore store, Clock clock, Registry flags) {
        return new BatchedPerformanceObligationTargetDesk(
                store,
                BatchedPerformanceObligationTargetRules.defaultBatchedPerformanceObligationTargetValidator(),
                clock,
                new ArrayList<>(),
                BatchedPerformanceObligationTargetEngines.defaultBatchedPerformanceObligationTargetEngine(flags));
    }
}

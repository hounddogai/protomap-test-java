package com.acme.finance.revrec.performanceobligation.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BatchedPerformanceObligationCycleWorkflows {
    private BatchedPerformanceObligationCycleWorkflows() {}

    public static BatchedPerformanceObligationCycleManager newBatchedPerformanceObligationCycleManager(BatchedPerformanceObligationCycleStore store, Clock clock) {
        return new BatchedPerformanceObligationCycleManager(
                store,
                BatchedPerformanceObligationCycleRules.defaultBatchedPerformanceObligationCycleValidator(),
                clock,
                new ArrayList<>(),
                BatchedPerformanceObligationCycleEngines.defaultBatchedPerformanceObligationCycleEngine());
    }
}

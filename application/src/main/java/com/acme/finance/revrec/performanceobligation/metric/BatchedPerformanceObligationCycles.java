package com.acme.finance.revrec.performanceobligation.metric;

public final class BatchedPerformanceObligationCycles {
    private BatchedPerformanceObligationCycles() {}

    /** Starts a batched performance obligation cycle in status requested. */
    public static BatchedPerformanceObligationCycle newBatchedPerformanceObligationCycle(String code, String name) {
        return new BatchedPerformanceObligationCycle(
                code,
                name,
                "",
                false,
                0.0,
                "",
                false,
                "",
                0.0,
                BatchedPerformanceObligationCycleStatus.REQUESTED);
    }
}

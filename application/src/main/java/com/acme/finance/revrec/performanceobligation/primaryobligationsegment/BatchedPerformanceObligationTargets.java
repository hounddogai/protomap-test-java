package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

public final class BatchedPerformanceObligationTargets {
    private BatchedPerformanceObligationTargets() {}

    /** Starts a batched performance obligation target in status proposed. */
    public static BatchedPerformanceObligationTarget newBatchedPerformanceObligationTarget(String code, String label) {
        return new BatchedPerformanceObligationTarget(
                code,
                label,
                0.0,
                "",
                0,
                "",
                BatchedPerformanceObligationTargetStatus.PROPOSED);
    }
}

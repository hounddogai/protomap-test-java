package com.acme.finance.investor.allocation.metric;

public final class AllocationMetrics {
    private AllocationMetrics() {}

    /** Starts a allocation metric in status proposed. */
    public static AllocationMetric newAllocationMetric(String code, String name) {
        return new AllocationMetric(code, name, false, 0.0, "", "", 0, AllocationMetricStatus.PROPOSED);
    }
}

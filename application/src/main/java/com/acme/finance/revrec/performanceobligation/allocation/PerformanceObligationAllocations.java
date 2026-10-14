package com.acme.finance.revrec.performanceobligation.allocation;

public final class PerformanceObligationAllocations {
    private PerformanceObligationAllocations() {}

    /** Starts a performance obligation allocation in status draft. */
    public static PerformanceObligationAllocation newPerformanceObligationAllocation(String code, String name) {
        return new PerformanceObligationAllocation(
                code,
                name,
                0,
                0,
                0.0,
                0.0,
                0,
                0.0,
                "",
                "",
                0,
                PerformanceObligationAllocationStatus.DRAFT);
    }
}

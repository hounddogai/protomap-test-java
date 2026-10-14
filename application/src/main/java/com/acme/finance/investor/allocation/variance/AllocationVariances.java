package com.acme.finance.investor.allocation.variance;

public final class AllocationVariances {
    private AllocationVariances() {}

    /** Starts a allocation variance in status proposed. */
    public static AllocationVariance newAllocationVariance(String code, String title) {
        return new AllocationVariance(code, title, "", 0.0, "", 0, "", AllocationVarianceStatus.PROPOSED);
    }
}

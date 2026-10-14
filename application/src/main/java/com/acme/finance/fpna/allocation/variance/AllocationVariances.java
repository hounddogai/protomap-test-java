package com.acme.finance.fpna.allocation.variance;

public final class AllocationVariances {
    private AllocationVariances() {}

    /** Starts a allocation variance in status requested. */
    public static AllocationVariance newAllocationVariance(String code, String name) {
        return new AllocationVariance(
                code,
                name,
                "",
                "",
                "",
                "",
                false,
                0.0,
                0.0,
                0,
                "",
                AllocationVarianceStatus.REQUESTED);
    }
}

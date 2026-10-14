package com.acme.finance.fpna.allocation.estimate;

public final class AllocationEstimates {
    private AllocationEstimates() {}

    /** Starts a allocation estimate in status draft. */
    public static AllocationEstimate newAllocationEstimate(String code, String name) {
        return new AllocationEstimate(code, name, 0, 0, 0.0, 0.0, AllocationEstimateStatus.DRAFT);
    }
}

package com.acme.finance.investor.allocation.estimate;

import java.util.ArrayList;

public final class AllocationEstimates {
    private AllocationEstimates() {}

    /** Starts a allocation estimate in status requested. */
    public static AllocationEstimate newAllocationEstimate(String code, String name) {
        return new AllocationEstimate(
                code,
                name,
                0,
                new ArrayList<>(),
                "",
                "",
                0.0,
                0,
                0,
                0.0,
                AllocationEstimateStatus.REQUESTED);
    }
}

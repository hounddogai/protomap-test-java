package com.acme.finance.investor.allocation.adjustment;

import java.util.ArrayList;

public final class AllocationAdjustments {
    private AllocationAdjustments() {}

    /** Starts a allocation adjustment in status new. */
    public static AllocationAdjustment newAllocationAdjustment(String code, String label) {
        return new AllocationAdjustment(
                code,
                label,
                "",
                "",
                "",
                false,
                0.0,
                0,
                new ArrayList<>(),
                AllocationAdjustmentStatus.NEW);
    }
}

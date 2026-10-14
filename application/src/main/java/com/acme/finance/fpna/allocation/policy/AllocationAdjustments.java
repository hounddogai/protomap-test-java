package com.acme.finance.fpna.allocation.policy;

public final class AllocationAdjustments {
    private AllocationAdjustments() {}

    /** Starts a allocation adjustment in status open. */
    public static AllocationAdjustment newAllocationAdjustment(String code, String name) {
        return new AllocationAdjustment(code, name, "", 0.0, false, false, AllocationAdjustmentStatus.OPEN);
    }
}

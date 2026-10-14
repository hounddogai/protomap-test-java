package com.acme.finance.investor.allocation.pendingallocationadjustment;

public final class CappedAllocationAdjustments {
    private CappedAllocationAdjustments() {}

    /** Starts a capped allocation adjustment in status created. */
    public static CappedAllocationAdjustment newCappedAllocationAdjustment(String code, String label) {
        return new CappedAllocationAdjustment(
                code,
                label,
                0,
                0,
                0.0,
                0,
                "",
                0.0,
                CappedAllocationAdjustmentStatus.CREATED);
    }
}

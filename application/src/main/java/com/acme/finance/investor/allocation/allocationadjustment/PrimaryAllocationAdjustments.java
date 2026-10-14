package com.acme.finance.investor.allocation.allocationadjustment;

public final class PrimaryAllocationAdjustments {
    private PrimaryAllocationAdjustments() {}

    /** Starts a primary allocation adjustment in status created. */
    public static PrimaryAllocationAdjustment newPrimaryAllocationAdjustment(String code, String name) {
        return new PrimaryAllocationAdjustment(code, name, "", false, 0, PrimaryAllocationAdjustmentStatus.CREATED);
    }
}

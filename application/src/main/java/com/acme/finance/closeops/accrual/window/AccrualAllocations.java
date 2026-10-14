package com.acme.finance.closeops.accrual.window;

public final class AccrualAllocations {
    private AccrualAllocations() {}

    /** Starts a accrual allocation in status requested. */
    public static AccrualAllocation newAccrualAllocation(String code, String label) {
        return new AccrualAllocation(
                code,
                label,
                0,
                0,
                0,
                false,
                "",
                "",
                "",
                0.0,
                "",
                AccrualAllocationStatus.REQUESTED);
    }
}

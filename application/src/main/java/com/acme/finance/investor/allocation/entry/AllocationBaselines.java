package com.acme.finance.investor.allocation.entry;

public final class AllocationBaselines {
    private AllocationBaselines() {}

    /** Starts a allocation baseline in status proposed. */
    public static AllocationBaseline newAllocationBaseline(String code, String label) {
        return new AllocationBaseline(code, label, "", 0, "", 0, 0, 0, "", 0, AllocationBaselineStatus.PROPOSED);
    }
}

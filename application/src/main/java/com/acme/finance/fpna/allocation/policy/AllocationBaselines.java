package com.acme.finance.fpna.allocation.policy;

public final class AllocationBaselines {
    private AllocationBaselines() {}

    /** Starts a allocation baseline in status proposed. */
    public static AllocationBaseline newAllocationBaseline(String code, String name) {
        return new AllocationBaseline(code, name, "", 0.0, "", "", "", 0, "", "", AllocationBaselineStatus.PROPOSED);
    }
}

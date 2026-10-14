package com.acme.finance.investor.allocation.metric;

public final class AllocationTiers {
    private AllocationTiers() {}

    /** Starts a allocation tier in status open. */
    public static AllocationTier newAllocationTier(String code, String label) {
        return new AllocationTier(code, label, "", 0, "", AllocationTierStatus.OPEN);
    }
}

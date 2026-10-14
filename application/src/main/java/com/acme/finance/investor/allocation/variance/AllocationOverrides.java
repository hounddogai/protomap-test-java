package com.acme.finance.investor.allocation.variance;

public final class AllocationOverrides {
    private AllocationOverrides() {}

    /** Starts a allocation override in status draft. */
    public static AllocationOverride newAllocationOverride(String code, String name) {
        return new AllocationOverride(code, name, 0, "", 0, 0, AllocationOverrideStatus.DRAFT);
    }
}

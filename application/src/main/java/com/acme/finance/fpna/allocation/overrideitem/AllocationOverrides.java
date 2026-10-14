package com.acme.finance.fpna.allocation.overrideitem;

public final class AllocationOverrides {
    private AllocationOverrides() {}

    /** Starts a allocation override in status open. */
    public static AllocationOverride newAllocationOverride(String code, String label) {
        return new AllocationOverride(code, label, 0, "", 0.0, "", "", "", 0.0, 0, AllocationOverrideStatus.OPEN);
    }
}

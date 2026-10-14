package com.acme.finance.investor.allocation.window;

public final class AllocationTargets {
    private AllocationTargets() {}

    /** Starts a allocation target in status created. */
    public static AllocationTarget newAllocationTarget(String code, String label) {
        return new AllocationTarget(code, label, 0.0, 0.0, "", "", false, "", AllocationTargetStatus.CREATED);
    }
}

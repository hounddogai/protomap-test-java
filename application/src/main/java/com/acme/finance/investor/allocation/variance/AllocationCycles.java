package com.acme.finance.investor.allocation.variance;

public final class AllocationCycles {
    private AllocationCycles() {}

    /** Starts a allocation cycle in status created. */
    public static AllocationCycle newAllocationCycle(String code, String title) {
        return new AllocationCycle(code, title, 0, 0.0, 0.0, "", "", "", 0, 0, AllocationCycleStatus.CREATED);
    }
}

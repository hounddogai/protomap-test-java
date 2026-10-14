package com.acme.finance.investor.allocation.allocationadjustment;

public final class AllocationGroups {
    private AllocationGroups() {}

    /** Starts a allocation group in status created. */
    public static AllocationGroup newAllocationGroup(String code, String label) {
        return new AllocationGroup(code, label, "", false, false, 0.0, AllocationGroupStatus.CREATED);
    }
}

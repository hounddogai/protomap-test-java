package com.acme.finance.investor.allocation.entry;

public final class AllocationEntries {
    private AllocationEntries() {}

    /** Starts a allocation entry in status draft. */
    public static AllocationEntry newAllocationEntry(String code, String name) {
        return new AllocationEntry(code, name, 0.0, 0.0, 0, "", 0.0, AllocationEntryStatus.DRAFT);
    }
}

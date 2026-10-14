package com.acme.finance.fpna.allocation.agreement;

public final class AllocationEntries {
    private AllocationEntries() {}

    /** Starts a allocation entry in status draft. */
    public static AllocationEntry newAllocationEntry(String code, String title) {
        return new AllocationEntry(code, title, 0, 0.0, 0.0, 0.0, 0, 0, "", 0.0, AllocationEntryStatus.DRAFT);
    }
}

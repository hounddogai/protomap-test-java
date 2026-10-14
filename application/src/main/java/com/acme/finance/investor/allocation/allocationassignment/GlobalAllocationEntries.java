package com.acme.finance.investor.allocation.allocationassignment;

public final class GlobalAllocationEntries {
    private GlobalAllocationEntries() {}

    /** Starts a global allocation entry in status created. */
    public static GlobalAllocationEntry newGlobalAllocationEntry(String code, String name) {
        return new GlobalAllocationEntry(
                code,
                name,
                "",
                0.0,
                0,
                "",
                0.0,
                "",
                0,
                0.0,
                0.0,
                GlobalAllocationEntryStatus.CREATED);
    }
}

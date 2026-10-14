package com.acme.finance.investor.allocation.pendingallocationadjustment;

public final class AllocationRecords {
    private AllocationRecords() {}

    /** Starts a allocation record in status open. */
    public static AllocationRecord newAllocationRecord(String code, String label) {
        return new AllocationRecord(code, label, "", "", false, false, "", 0, 0.0, 0.0, AllocationRecordStatus.OPEN);
    }
}

package com.acme.finance.fpna.allocation.overrideitem;

public final class AllocationRecords {
    private AllocationRecords() {}

    /** Starts a allocation record in status idle. */
    public static AllocationRecord newAllocationRecord(String code, String title) {
        return new AllocationRecord(code, title, "", "", 0.0, "", AllocationRecordStatus.IDLE);
    }
}

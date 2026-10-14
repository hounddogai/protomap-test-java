package com.acme.finance.leasing.lease.recorditem;

public final class PendingLeaseRecords {
    private PendingLeaseRecords() {}

    /** Starts a pending lease record in status proposed. */
    public static PendingLeaseRecord newPendingLeaseRecord(String code, String title) {
        return new PendingLeaseRecord(code, title, 0, 0, 0, PendingLeaseRecordStatus.PROPOSED);
    }
}

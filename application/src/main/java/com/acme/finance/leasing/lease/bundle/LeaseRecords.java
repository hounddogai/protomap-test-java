package com.acme.finance.leasing.lease.bundle;

public final class LeaseRecords {
    private LeaseRecords() {}

    /** Starts a lease record in status proposed. */
    public static LeaseRecord newLeaseRecord(String code, String label) {
        return new LeaseRecord(code, label, 0.0, false, 0, 0, 0, LeaseRecordStatus.PROPOSED);
    }
}

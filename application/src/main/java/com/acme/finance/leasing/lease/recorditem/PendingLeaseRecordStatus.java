package com.acme.finance.leasing.lease.recorditem;

/** Where a pending lease record is in its life cycle. */
public enum PendingLeaseRecordStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PendingLeaseRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

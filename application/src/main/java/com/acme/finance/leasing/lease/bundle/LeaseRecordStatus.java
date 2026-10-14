package com.acme.finance.leasing.lease.bundle;

/** Where a lease record is in its life cycle. */
public enum LeaseRecordStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    LeaseRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

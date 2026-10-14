package com.acme.finance.leasing.lease.bundle;

/** Where a pending lease override is in its life cycle. */
public enum PendingLeaseOverrideStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PendingLeaseOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

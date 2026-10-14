package com.acme.finance.leasing.lease.exception;

/** Where a scheduled lease estimate is in its life cycle. */
public enum ScheduledLeaseEstimateStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ScheduledLeaseEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

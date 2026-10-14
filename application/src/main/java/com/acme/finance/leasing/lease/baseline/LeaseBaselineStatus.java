package com.acme.finance.leasing.lease.baseline;

/** Where a lease baseline is in its life cycle. */
public enum LeaseBaselineStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LeaseBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.leasing.lease.threshold;

/** Where a lease threshold is in its life cycle. */
public enum LeaseThresholdStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LeaseThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

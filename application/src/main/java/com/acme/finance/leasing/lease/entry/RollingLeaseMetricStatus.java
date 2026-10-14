package com.acme.finance.leasing.lease.entry;

/** Where a rolling lease metric is in its life cycle. */
public enum RollingLeaseMetricStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    RollingLeaseMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

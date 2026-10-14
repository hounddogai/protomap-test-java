package com.acme.finance.leasing.rightofuse.assignment;

/** Where a right of use metric is in its life cycle. */
public enum RightOfUseMetricStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    RightOfUseMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

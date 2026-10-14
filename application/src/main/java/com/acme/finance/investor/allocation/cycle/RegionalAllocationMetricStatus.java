package com.acme.finance.investor.allocation.cycle;

/** Where a regional allocation metric is in its life cycle. */
public enum RegionalAllocationMetricStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    RegionalAllocationMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

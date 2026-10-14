package com.acme.finance.revrec.performanceobligation.entry;

/** Where a performance obligation group is in its life cycle. */
public enum PerformanceObligationGroupStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PerformanceObligationGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.revrec.performanceobligation.adjustment;

/** Where a performance obligation target is in its life cycle. */
public enum PerformanceObligationTargetStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PerformanceObligationTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

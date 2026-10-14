package com.acme.finance.revrec.performanceobligation.cycle;

/** Where a performance obligation cycle is in its life cycle. */
public enum PerformanceObligationCycleStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PerformanceObligationCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

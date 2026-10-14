package com.acme.finance.revrec.performanceobligation.metric;

/** Where a batched performance obligation cycle is in its life cycle. */
public enum BatchedPerformanceObligationCycleStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    BatchedPerformanceObligationCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.revrec.performanceobligation.window;

/** Where a performance obligation threshold is in its life cycle. */
public enum PerformanceObligationThresholdStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PerformanceObligationThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

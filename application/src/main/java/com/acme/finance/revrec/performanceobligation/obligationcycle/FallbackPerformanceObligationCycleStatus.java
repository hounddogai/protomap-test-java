package com.acme.finance.revrec.performanceobligation.obligationcycle;

/** Where a fallback performance obligation cycle is in its life cycle. */
public enum FallbackPerformanceObligationCycleStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    FallbackPerformanceObligationCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

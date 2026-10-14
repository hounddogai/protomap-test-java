package com.acme.finance.revrec.performanceobligation.adjustment;

/** Where a scheduled performance obligation adjustment is in its life cycle. */
public enum ScheduledPerformanceObligationAdjustmentStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ScheduledPerformanceObligationAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

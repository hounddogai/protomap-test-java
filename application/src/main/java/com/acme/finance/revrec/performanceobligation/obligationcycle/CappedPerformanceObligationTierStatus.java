package com.acme.finance.revrec.performanceobligation.obligationcycle;

/** Where a capped performance obligation tier is in its life cycle. */
public enum CappedPerformanceObligationTierStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    CappedPerformanceObligationTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

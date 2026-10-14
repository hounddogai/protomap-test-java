package com.acme.finance.revrec.performanceobligation.template;

/** Where a performance obligation override is in its life cycle. */
public enum PerformanceObligationOverrideStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PerformanceObligationOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

/** Where a tiered performance obligation exception is in its life cycle. */
public enum TieredPerformanceObligationExceptionStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    TieredPerformanceObligationExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

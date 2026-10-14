package com.acme.finance.revrec.performanceobligation.obligationentry;

/** Where a performance obligation exception is in its life cycle. */
public enum PerformanceObligationExceptionStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PerformanceObligationExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

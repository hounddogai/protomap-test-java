package com.acme.finance.revrec.performanceobligation.allocation;

/** Where a rolling performance obligation threshold is in its life cycle. */
public enum RollingPerformanceObligationThresholdStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RollingPerformanceObligationThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

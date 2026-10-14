package com.acme.finance.revrec.performanceobligation.obligationsegment;

/** Where a strict performance obligation checkpoint is in its life cycle. */
public enum StrictPerformanceObligationCheckpointStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    StrictPerformanceObligationCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

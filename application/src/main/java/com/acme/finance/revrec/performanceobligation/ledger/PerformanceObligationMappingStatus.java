package com.acme.finance.revrec.performanceobligation.ledger;

/** Where a performance obligation mapping is in its life cycle. */
public enum PerformanceObligationMappingStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PerformanceObligationMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

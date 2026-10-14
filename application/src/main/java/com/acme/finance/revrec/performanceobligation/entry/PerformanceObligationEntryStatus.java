package com.acme.finance.revrec.performanceobligation.entry;

/** Where a performance obligation entry is in its life cycle. */
public enum PerformanceObligationEntryStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PerformanceObligationEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

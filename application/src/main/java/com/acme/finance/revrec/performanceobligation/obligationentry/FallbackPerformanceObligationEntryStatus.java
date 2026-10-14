package com.acme.finance.revrec.performanceobligation.obligationentry;

/** Where a fallback performance obligation entry is in its life cycle. */
public enum FallbackPerformanceObligationEntryStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    FallbackPerformanceObligationEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.revrec.performanceobligation.obligationcycle;

/** Where a legacy performance obligation preference is in its life cycle. */
public enum LegacyPerformanceObligationPreferenceStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    LegacyPerformanceObligationPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.revrec.performanceobligation.metric;

/** Where a performance obligation metric is in its life cycle. */
public enum PerformanceObligationMetricStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    PerformanceObligationMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

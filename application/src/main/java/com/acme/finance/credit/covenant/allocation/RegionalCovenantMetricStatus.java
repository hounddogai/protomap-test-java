package com.acme.finance.credit.covenant.allocation;

/** Where a regional covenant metric is in its life cycle. */
public enum RegionalCovenantMetricStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    RegionalCovenantMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

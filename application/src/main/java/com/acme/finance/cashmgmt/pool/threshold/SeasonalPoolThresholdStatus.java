package com.acme.finance.cashmgmt.pool.threshold;

/** Where a seasonal pool threshold is in its life cycle. */
public enum SeasonalPoolThresholdStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    SeasonalPoolThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

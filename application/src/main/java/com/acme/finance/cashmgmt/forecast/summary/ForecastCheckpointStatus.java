package com.acme.finance.cashmgmt.forecast.summary;

/** Where a forecast checkpoint is in its life cycle. */
public enum ForecastCheckpointStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    ForecastCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

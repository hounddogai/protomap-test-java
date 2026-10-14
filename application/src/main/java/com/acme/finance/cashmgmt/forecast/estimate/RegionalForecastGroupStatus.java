package com.acme.finance.cashmgmt.forecast.estimate;

/** Where a regional forecast group is in its life cycle. */
public enum RegionalForecastGroupStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    RegionalForecastGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

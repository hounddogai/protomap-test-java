package com.acme.finance.leasing.remeasurement.remeasurementsummary;

/** Where a rolling remeasurement summary is in its life cycle. */
public enum RollingRemeasurementSummaryStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    RollingRemeasurementSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

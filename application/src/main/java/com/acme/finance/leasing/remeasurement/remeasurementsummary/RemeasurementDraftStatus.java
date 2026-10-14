package com.acme.finance.leasing.remeasurement.remeasurementsummary;

/** Where a remeasurement draft is in its life cycle. */
public enum RemeasurementDraftStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    RemeasurementDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

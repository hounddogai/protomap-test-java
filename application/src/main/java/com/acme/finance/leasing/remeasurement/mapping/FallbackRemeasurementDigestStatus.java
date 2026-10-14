package com.acme.finance.leasing.remeasurement.mapping;

/** Where a fallback remeasurement digest is in its life cycle. */
public enum FallbackRemeasurementDigestStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    FallbackRemeasurementDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.leasing.remeasurement.claim;

/** Where a legacy remeasurement claim is in its life cycle. */
public enum LegacyRemeasurementClaimStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    LegacyRemeasurementClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

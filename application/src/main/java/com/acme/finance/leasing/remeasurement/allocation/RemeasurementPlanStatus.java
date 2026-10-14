package com.acme.finance.leasing.remeasurement.allocation;

/** Where a remeasurement plan is in its life cycle. */
public enum RemeasurementPlanStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RemeasurementPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

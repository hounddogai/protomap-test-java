package com.acme.finance.leasing.remeasurement.plan;

/** Where a strict remeasurement plan is in its life cycle. */
public enum StrictRemeasurementPlanStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    StrictRemeasurementPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

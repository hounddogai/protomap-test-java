package com.acme.finance.leasing.remeasurement.remeasurementsummary;

/** Where a rolling remeasurement checkpoint is in its life cycle. */
public enum RollingRemeasurementCheckpointStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    RollingRemeasurementCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

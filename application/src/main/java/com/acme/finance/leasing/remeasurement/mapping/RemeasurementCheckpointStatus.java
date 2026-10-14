package com.acme.finance.leasing.remeasurement.mapping;

/** Where a remeasurement checkpoint is in its life cycle. */
public enum RemeasurementCheckpointStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    RemeasurementCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

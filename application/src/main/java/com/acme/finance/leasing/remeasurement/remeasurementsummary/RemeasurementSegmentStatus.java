package com.acme.finance.leasing.remeasurement.remeasurementsummary;

/** Where a remeasurement segment is in its life cycle. */
public enum RemeasurementSegmentStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    RemeasurementSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.leasing.remeasurement.mapping;

/** Where a rolling remeasurement mapping is in its life cycle. */
public enum RollingRemeasurementMappingStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    RollingRemeasurementMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

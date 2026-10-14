package com.acme.finance.leasing.remeasurement.baseline;

/** Where a tiered remeasurement adjustment is in its life cycle. */
public enum TieredRemeasurementAdjustmentStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    TieredRemeasurementAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

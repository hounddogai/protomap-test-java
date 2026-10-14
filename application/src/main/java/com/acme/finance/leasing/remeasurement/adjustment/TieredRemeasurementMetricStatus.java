package com.acme.finance.leasing.remeasurement.adjustment;

/** Where a tiered remeasurement metric is in its life cycle. */
public enum TieredRemeasurementMetricStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    TieredRemeasurementMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

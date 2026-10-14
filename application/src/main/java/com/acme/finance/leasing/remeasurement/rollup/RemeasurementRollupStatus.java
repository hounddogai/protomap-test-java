package com.acme.finance.leasing.remeasurement.rollup;

/** Where a remeasurement rollup is in its life cycle. */
public enum RemeasurementRollupStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RemeasurementRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

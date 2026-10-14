package com.acme.finance.leasing.remeasurement.summary;

/** Where a remeasurement cycle is in its life cycle. */
public enum RemeasurementCycleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RemeasurementCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

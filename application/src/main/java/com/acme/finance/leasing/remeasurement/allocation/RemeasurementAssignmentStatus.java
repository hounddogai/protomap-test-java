package com.acme.finance.leasing.remeasurement.allocation;

/** Where a remeasurement assignment is in its life cycle. */
public enum RemeasurementAssignmentStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RemeasurementAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.leasing.remeasurement.checkpoint;

/** Where a capped remeasurement checkpoint is in its life cycle. */
public enum CappedRemeasurementCheckpointStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    CappedRemeasurementCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

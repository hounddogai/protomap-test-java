package com.acme.finance.cashmgmt.pool.segment;

/** Where a weighted pool assignment is in its life cycle. */
public enum WeightedPoolAssignmentStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    WeightedPoolAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

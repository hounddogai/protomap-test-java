package com.acme.finance.cashmgmt.sweep.sweepcycle;

/** Where a sweep assignment is in its life cycle. */
public enum SweepAssignmentStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    SweepAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

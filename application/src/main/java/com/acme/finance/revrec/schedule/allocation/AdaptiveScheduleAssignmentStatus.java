package com.acme.finance.revrec.schedule.allocation;

/** Where a adaptive schedule assignment is in its life cycle. */
public enum AdaptiveScheduleAssignmentStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    AdaptiveScheduleAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

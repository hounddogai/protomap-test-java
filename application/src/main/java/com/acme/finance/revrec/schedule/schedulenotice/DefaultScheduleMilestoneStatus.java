package com.acme.finance.revrec.schedule.schedulenotice;

/** Where a default schedule milestone is in its life cycle. */
public enum DefaultScheduleMilestoneStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    DefaultScheduleMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

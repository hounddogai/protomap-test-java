package com.acme.finance.revrec.schedule.threshold;

/** Where a schedule threshold is in its life cycle. */
public enum ScheduleThresholdStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ScheduleThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

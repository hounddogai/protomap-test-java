package com.acme.finance.revrec.schedule.schedulesummary;

/** Where a schedule mapping is in its life cycle. */
public enum ScheduleMappingStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ScheduleMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

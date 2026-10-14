package com.acme.finance.revrec.schedule.segment;

/** Where a schedule manifest is in its life cycle. */
public enum ScheduleManifestStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ScheduleManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

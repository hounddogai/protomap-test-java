package com.acme.finance.revrec.schedule.agreement;

/** Where a legacy schedule snapshot is in its life cycle. */
public enum LegacyScheduleSnapshotStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LegacyScheduleSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

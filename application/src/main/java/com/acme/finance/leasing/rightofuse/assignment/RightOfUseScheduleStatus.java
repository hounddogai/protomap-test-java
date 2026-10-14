package com.acme.finance.leasing.rightofuse.assignment;

/** Where a right of use schedule is in its life cycle. */
public enum RightOfUseScheduleStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    RightOfUseScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

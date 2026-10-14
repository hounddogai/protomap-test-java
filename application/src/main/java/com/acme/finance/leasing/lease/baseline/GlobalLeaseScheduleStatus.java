package com.acme.finance.leasing.lease.baseline;

/** Where a global lease schedule is in its life cycle. */
public enum GlobalLeaseScheduleStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    GlobalLeaseScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.cashmgmt.sweep.cycle;

/** Where a sweep exception is in its life cycle. */
public enum SweepExceptionStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    SweepExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

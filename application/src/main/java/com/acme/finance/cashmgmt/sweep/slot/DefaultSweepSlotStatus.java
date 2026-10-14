package com.acme.finance.cashmgmt.sweep.slot;

/** Where a default sweep slot is in its life cycle. */
public enum DefaultSweepSlotStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    DefaultSweepSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

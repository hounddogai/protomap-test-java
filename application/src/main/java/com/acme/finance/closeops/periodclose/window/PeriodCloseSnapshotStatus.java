package com.acme.finance.closeops.periodclose.window;

/** Where a period close snapshot is in its life cycle. */
public enum PeriodCloseSnapshotStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PeriodCloseSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

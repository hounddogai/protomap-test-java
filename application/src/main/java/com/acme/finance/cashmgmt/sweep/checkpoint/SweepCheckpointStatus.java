package com.acme.finance.cashmgmt.sweep.checkpoint;

/** Where a sweep checkpoint is in its life cycle. */
public enum SweepCheckpointStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    SweepCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.cashmgmt.sweep.review;

/** Where a global sweep slot is in its life cycle. */
public enum GlobalSweepSlotStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    GlobalSweepSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

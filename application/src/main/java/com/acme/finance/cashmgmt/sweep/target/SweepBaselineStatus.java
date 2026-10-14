package com.acme.finance.cashmgmt.sweep.target;

/** Where a sweep baseline is in its life cycle. */
public enum SweepBaselineStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    SweepBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

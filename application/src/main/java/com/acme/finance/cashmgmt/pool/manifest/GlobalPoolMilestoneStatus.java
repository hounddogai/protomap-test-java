package com.acme.finance.cashmgmt.pool.manifest;

/** Where a global pool milestone is in its life cycle. */
public enum GlobalPoolMilestoneStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    GlobalPoolMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

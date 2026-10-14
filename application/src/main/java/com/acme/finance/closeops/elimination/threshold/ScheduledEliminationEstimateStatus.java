package com.acme.finance.closeops.elimination.threshold;

/** Where a scheduled elimination estimate is in its life cycle. */
public enum ScheduledEliminationEstimateStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ScheduledEliminationEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

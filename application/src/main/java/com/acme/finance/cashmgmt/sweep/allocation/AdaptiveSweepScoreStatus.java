package com.acme.finance.cashmgmt.sweep.allocation;

/** Where a adaptive sweep score is in its life cycle. */
public enum AdaptiveSweepScoreStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    AdaptiveSweepScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

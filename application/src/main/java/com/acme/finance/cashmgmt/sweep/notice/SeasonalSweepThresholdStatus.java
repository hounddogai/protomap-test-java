package com.acme.finance.cashmgmt.sweep.notice;

/** Where a seasonal sweep threshold is in its life cycle. */
public enum SeasonalSweepThresholdStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    SeasonalSweepThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

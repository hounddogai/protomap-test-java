package com.acme.finance.taxops.filing.adjustment;

/** Where a filing adjustment is in its life cycle. */
public enum FilingAdjustmentStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    FilingAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

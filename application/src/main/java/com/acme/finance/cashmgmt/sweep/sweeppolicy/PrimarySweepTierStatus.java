package com.acme.finance.cashmgmt.sweep.sweeppolicy;

/** Where a primary sweep tier is in its life cycle. */
public enum PrimarySweepTierStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PrimarySweepTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

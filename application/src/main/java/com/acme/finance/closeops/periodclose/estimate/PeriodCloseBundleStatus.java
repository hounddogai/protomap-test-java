package com.acme.finance.closeops.periodclose.estimate;

/** Where a period close bundle is in its life cycle. */
public enum PeriodCloseBundleStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PeriodCloseBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.taxops.filing.filingadjustment;

/** Where a global filing adjustment is in its life cycle. */
public enum GlobalFilingAdjustmentStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    GlobalFilingAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

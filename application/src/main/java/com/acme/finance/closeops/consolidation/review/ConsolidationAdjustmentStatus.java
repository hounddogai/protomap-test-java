package com.acme.finance.closeops.consolidation.review;

/** Where a consolidation adjustment is in its life cycle. */
public enum ConsolidationAdjustmentStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ConsolidationAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

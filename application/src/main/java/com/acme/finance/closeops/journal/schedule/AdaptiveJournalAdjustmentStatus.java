package com.acme.finance.closeops.journal.schedule;

/** Where a adaptive journal adjustment is in its life cycle. */
public enum AdaptiveJournalAdjustmentStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    AdaptiveJournalAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

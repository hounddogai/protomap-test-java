package com.acme.finance.closeops.consolidation.snapshot;

/** Where a scheduled consolidation claim is in its life cycle. */
public enum ScheduledConsolidationClaimStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ScheduledConsolidationClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

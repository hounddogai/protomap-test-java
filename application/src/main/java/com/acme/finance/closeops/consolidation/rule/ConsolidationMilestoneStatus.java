package com.acme.finance.closeops.consolidation.rule;

/** Where a consolidation milestone is in its life cycle. */
public enum ConsolidationMilestoneStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ConsolidationMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

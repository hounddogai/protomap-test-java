package com.acme.finance.closeops.elimination.segment;

/** Where a capped elimination plan is in its life cycle. */
public enum CappedEliminationPlanStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    CappedEliminationPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

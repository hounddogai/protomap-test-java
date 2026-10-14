package com.acme.finance.closeops.accrual.milestone;

/** Where a adaptive accrual milestone is in its life cycle. */
public enum AdaptiveAccrualMilestoneStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    AdaptiveAccrualMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

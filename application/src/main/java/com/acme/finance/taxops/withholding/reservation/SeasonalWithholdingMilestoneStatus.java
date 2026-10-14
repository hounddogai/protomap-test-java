package com.acme.finance.taxops.withholding.reservation;

/** Where a seasonal withholding milestone is in its life cycle. */
public enum SeasonalWithholdingMilestoneStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    SeasonalWithholdingMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

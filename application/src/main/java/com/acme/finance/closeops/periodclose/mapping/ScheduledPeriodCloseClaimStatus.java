package com.acme.finance.closeops.periodclose.mapping;

/** Where a scheduled period close claim is in its life cycle. */
public enum ScheduledPeriodCloseClaimStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ScheduledPeriodCloseClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.closeops.periodclose.agreement;

/** Where a pending period close claim is in its life cycle. */
public enum PendingPeriodCloseClaimStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PendingPeriodCloseClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

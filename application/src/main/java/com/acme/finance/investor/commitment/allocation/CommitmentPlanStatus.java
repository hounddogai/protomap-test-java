package com.acme.finance.investor.commitment.allocation;

/** Where a commitment plan is in its life cycle. */
public enum CommitmentPlanStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    CommitmentPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

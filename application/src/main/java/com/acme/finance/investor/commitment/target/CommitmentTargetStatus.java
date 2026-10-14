package com.acme.finance.investor.commitment.target;

/** Where a commitment target is in its life cycle. */
public enum CommitmentTargetStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    CommitmentTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

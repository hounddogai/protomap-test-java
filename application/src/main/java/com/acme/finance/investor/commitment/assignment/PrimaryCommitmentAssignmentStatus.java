package com.acme.finance.investor.commitment.assignment;

/** Where a primary commitment assignment is in its life cycle. */
public enum PrimaryCommitmentAssignmentStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PrimaryCommitmentAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

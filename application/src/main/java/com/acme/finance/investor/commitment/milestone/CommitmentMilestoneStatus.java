package com.acme.finance.investor.commitment.milestone;

/** Where a commitment milestone is in its life cycle. */
public enum CommitmentMilestoneStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    CommitmentMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.investor.commitment.commitmentsnapshot;

/** Where a scheduled commitment snapshot is in its life cycle. */
public enum ScheduledCommitmentSnapshotStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    ScheduledCommitmentSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

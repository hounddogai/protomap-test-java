package com.acme.finance.investor.commitment.assignment;

/** Where a commitment snapshot is in its life cycle. */
public enum CommitmentSnapshotStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CommitmentSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

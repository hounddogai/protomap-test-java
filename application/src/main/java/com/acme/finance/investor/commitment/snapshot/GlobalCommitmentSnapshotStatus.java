package com.acme.finance.investor.commitment.snapshot;

/** Where a global commitment snapshot is in its life cycle. */
public enum GlobalCommitmentSnapshotStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    GlobalCommitmentSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

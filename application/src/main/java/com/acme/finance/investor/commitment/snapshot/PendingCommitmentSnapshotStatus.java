package com.acme.finance.investor.commitment.snapshot;

/** Where a pending commitment snapshot is in its life cycle. */
public enum PendingCommitmentSnapshotStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PendingCommitmentSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

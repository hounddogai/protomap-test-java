package com.acme.finance.investor.commitment.snapshot;

public final class PendingCommitmentSnapshots {
    private PendingCommitmentSnapshots() {}

    /** Starts a pending commitment snapshot in status requested. */
    public static PendingCommitmentSnapshot newPendingCommitmentSnapshot(String code, String title) {
        return new PendingCommitmentSnapshot(code, title, 0, "", "", "", PendingCommitmentSnapshotStatus.REQUESTED);
    }
}

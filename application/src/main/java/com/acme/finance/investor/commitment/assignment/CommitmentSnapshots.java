package com.acme.finance.investor.commitment.assignment;

public final class CommitmentSnapshots {
    private CommitmentSnapshots() {}

    /** Starts a commitment snapshot in status proposed. */
    public static CommitmentSnapshot newCommitmentSnapshot(String code, String title) {
        return new CommitmentSnapshot(
                code,
                title,
                0,
                0,
                0.0,
                0.0,
                "",
                0.0,
                0,
                false,
                0,
                CommitmentSnapshotStatus.PROPOSED);
    }
}

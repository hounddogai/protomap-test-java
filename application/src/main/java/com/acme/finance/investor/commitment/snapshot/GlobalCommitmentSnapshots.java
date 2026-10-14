package com.acme.finance.investor.commitment.snapshot;

public final class GlobalCommitmentSnapshots {
    private GlobalCommitmentSnapshots() {}

    /** Starts a global commitment snapshot in status proposed. */
    public static GlobalCommitmentSnapshot newGlobalCommitmentSnapshot(String code, String label) {
        return new GlobalCommitmentSnapshot(code, label, 0, "", 0.0, GlobalCommitmentSnapshotStatus.PROPOSED);
    }
}

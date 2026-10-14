package com.acme.finance.investor.commitment.commitmentsnapshot;

public final class ScheduledCommitmentSnapshots {
    private ScheduledCommitmentSnapshots() {}

    /** Starts a scheduled commitment snapshot in status open. */
    public static ScheduledCommitmentSnapshot newScheduledCommitmentSnapshot(String code, String title) {
        return new ScheduledCommitmentSnapshot(
                code,
                title,
                "",
                "",
                false,
                0,
                "",
                0,
                "",
                ScheduledCommitmentSnapshotStatus.OPEN);
    }
}

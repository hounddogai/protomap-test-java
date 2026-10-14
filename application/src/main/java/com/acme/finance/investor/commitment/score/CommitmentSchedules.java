package com.acme.finance.investor.commitment.score;

public final class CommitmentSchedules {
    private CommitmentSchedules() {}

    /** Starts a commitment schedule in status created. */
    public static CommitmentSchedule newCommitmentSchedule(String code, String label) {
        return new CommitmentSchedule(code, label, 0, 0.0, "", 0.0, 0.0, CommitmentScheduleStatus.CREATED);
    }
}

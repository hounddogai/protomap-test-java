package com.acme.finance.investor.commitment.forecast;

public final class CommitmentAdjustments {
    private CommitmentAdjustments() {}

    /** Starts a commitment adjustment in status idle. */
    public static CommitmentAdjustment newCommitmentAdjustment(String code, String name) {
        return new CommitmentAdjustment(code, name, 0.0, 0.0, 0.0, "", 0, "", 0, CommitmentAdjustmentStatus.IDLE);
    }
}

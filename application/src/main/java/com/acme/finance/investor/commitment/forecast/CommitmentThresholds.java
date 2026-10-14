package com.acme.finance.investor.commitment.forecast;

public final class CommitmentThresholds {
    private CommitmentThresholds() {}

    /** Starts a commitment threshold in status idle. */
    public static CommitmentThreshold newCommitmentThreshold(String code, String label) {
        return new CommitmentThreshold(code, label, 0.0, 0, "", 0, 0, 0.0, 0.0, 0, CommitmentThresholdStatus.IDLE);
    }
}

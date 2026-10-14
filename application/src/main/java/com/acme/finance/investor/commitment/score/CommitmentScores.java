package com.acme.finance.investor.commitment.score;

public final class CommitmentScores {
    private CommitmentScores() {}

    /** Starts a commitment score in status proposed. */
    public static CommitmentScore newCommitmentScore(String code, String label) {
        return new CommitmentScore(code, label, "", "", 0, "", "", "", CommitmentScoreStatus.PROPOSED);
    }
}

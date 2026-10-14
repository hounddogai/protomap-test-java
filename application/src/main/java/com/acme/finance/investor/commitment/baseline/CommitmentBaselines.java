package com.acme.finance.investor.commitment.baseline;

public final class CommitmentBaselines {
    private CommitmentBaselines() {}

    /** Starts a commitment baseline in status created. */
    public static CommitmentBaseline newCommitmentBaseline(String code, String title) {
        return new CommitmentBaseline(code, title, 0, 0, 0.0, false, 0.0, "", "", CommitmentBaselineStatus.CREATED);
    }
}

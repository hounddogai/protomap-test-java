package com.acme.finance.investor.commitment.target;

public final class CommitmentTargets {
    private CommitmentTargets() {}

    /** Starts a commitment target in status idle. */
    public static CommitmentTarget newCommitmentTarget(String code, String title) {
        return new CommitmentTarget(code, title, 0.0, "", 0.0, "", "", 0.0, 0, CommitmentTargetStatus.IDLE);
    }
}

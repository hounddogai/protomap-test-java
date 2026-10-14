package com.acme.finance.investor.commitment.milestone;

public final class CommitmentMilestones {
    private CommitmentMilestones() {}

    /** Starts a commitment milestone in status open. */
    public static CommitmentMilestone newCommitmentMilestone(String code, String name) {
        return new CommitmentMilestone(code, name, "", 0.0, 0.0, "", CommitmentMilestoneStatus.OPEN);
    }
}

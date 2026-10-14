package com.acme.finance.investor.commitment.milestone;

public final class CommitmentAssignments {
    private CommitmentAssignments() {}

    /** Starts a commitment assignment in status idle. */
    public static CommitmentAssignment newCommitmentAssignment(String code, String label) {
        return new CommitmentAssignment(code, label, 0.0, 0, 0.0, 0.0, "", CommitmentAssignmentStatus.IDLE);
    }
}

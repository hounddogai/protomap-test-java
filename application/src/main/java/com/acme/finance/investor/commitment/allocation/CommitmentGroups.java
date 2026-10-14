package com.acme.finance.investor.commitment.allocation;

public final class CommitmentGroups {
    private CommitmentGroups() {}

    /** Starts a commitment group in status open. */
    public static CommitmentGroup newCommitmentGroup(String code, String name) {
        return new CommitmentGroup(code, name, false, 0, 0, 0.0, "", false, CommitmentGroupStatus.OPEN);
    }
}

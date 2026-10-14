package com.acme.finance.investor.commitment.recorditem;

public final class CommitmentProfiles {
    private CommitmentProfiles() {}

    /** Starts a commitment profile in status draft. */
    public static CommitmentProfile newCommitmentProfile(String code, String name) {
        return new CommitmentProfile(code, name, 0, 0, "", "", 0, "", CommitmentProfileStatus.DRAFT);
    }
}

package com.acme.finance.investor.commitment.draft;

public final class CommitmentTiers {
    private CommitmentTiers() {}

    /** Starts a commitment tier in status requested. */
    public static CommitmentTier newCommitmentTier(String code, String label) {
        return new CommitmentTier(code, label, "", 0, 0.0, "", 0, "", CommitmentTierStatus.REQUESTED);
    }
}

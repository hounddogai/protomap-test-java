package com.acme.finance.investor.commitment.digest;

public final class CommitmentVariances {
    private CommitmentVariances() {}

    /** Starts a commitment variance in status proposed. */
    public static CommitmentVariance newCommitmentVariance(String code, String name) {
        return new CommitmentVariance(code, name, 0.0, "", "", 0, "", "", "", 0, CommitmentVarianceStatus.PROPOSED);
    }
}

package com.acme.finance.investor.commitment.snapshot;

public final class CommitmentBundles {
    private CommitmentBundles() {}

    /** Starts a commitment bundle in status requested. */
    public static CommitmentBundle newCommitmentBundle(String code, String name) {
        return new CommitmentBundle(code, name, "", 0, 0, 0.0, "", "", CommitmentBundleStatus.REQUESTED);
    }
}

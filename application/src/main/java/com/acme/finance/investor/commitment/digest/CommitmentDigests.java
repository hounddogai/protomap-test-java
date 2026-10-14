package com.acme.finance.investor.commitment.digest;

import java.util.HashMap;

public final class CommitmentDigests {
    private CommitmentDigests() {}

    /** Starts a commitment digest in status draft. */
    public static CommitmentDigest newCommitmentDigest(String code, String title) {
        return new CommitmentDigest(
                code,
                title,
                0,
                0,
                0.0,
                0,
                0.0,
                new HashMap<>(),
                0.0,
                0.0,
                0.0,
                CommitmentDigestStatus.DRAFT);
    }
}

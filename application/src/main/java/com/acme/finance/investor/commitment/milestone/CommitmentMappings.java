package com.acme.finance.investor.commitment.milestone;

import java.util.ArrayList;

public final class CommitmentMappings {
    private CommitmentMappings() {}

    /** Starts a commitment mapping in status created. */
    public static CommitmentMapping newCommitmentMapping(String code, String label) {
        return new CommitmentMapping(
                code,
                label,
                "",
                0,
                new ArrayList<>(),
                false,
                "",
                "",
                0.0,
                CommitmentMappingStatus.CREATED);
    }
}

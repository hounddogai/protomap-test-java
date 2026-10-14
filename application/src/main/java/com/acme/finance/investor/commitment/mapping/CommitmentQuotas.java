package com.acme.finance.investor.commitment.mapping;

import java.util.HashMap;

public final class CommitmentQuotas {
    private CommitmentQuotas() {}

    /** Starts a commitment quota in status requested. */
    public static CommitmentQuota newCommitmentQuota(String code, String label) {
        return new CommitmentQuota(
                code,
                label,
                0,
                "",
                0.0,
                "",
                0.0,
                new HashMap<>(),
                "",
                "",
                false,
                CommitmentQuotaStatus.REQUESTED);
    }
}

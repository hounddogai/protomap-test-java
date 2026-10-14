package com.acme.finance.investor.commitment.milestone;

import java.util.HashMap;

public final class CommitmentMetrics {
    private CommitmentMetrics() {}

    /** Starts a commitment metric in status created. */
    public static CommitmentMetric newCommitmentMetric(String code, String title) {
        return new CommitmentMetric(
                code,
                title,
                new HashMap<>(),
                0.0,
                "",
                0.0,
                0.0,
                "",
                0,
                0,
                0,
                CommitmentMetricStatus.CREATED);
    }
}

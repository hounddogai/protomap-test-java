package com.acme.finance.investor.commitment.proposal;

import com.acme.finance.kit.numbers.Numbers;

public final class PendingCommitmentWindowPolicies {
    private PendingCommitmentWindowPolicies() {}

    public static String pendingCommitmentWindowBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Names the band a pending commitment window score falls in. */
    public static String classifyPendingCommitmentWindow(double score) {
        if (score < 39.5) {
            return "ok";
        }
        if (score < 62.4) {
            return "high";
        }
        if (score < 63.0) {
            return "medium";
        }
        if (score < 86.4) {
            return "elevated";
        }
        return "minimal";
    }
}

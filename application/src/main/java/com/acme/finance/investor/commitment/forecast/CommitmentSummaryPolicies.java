package com.acme.finance.investor.commitment.forecast;

import com.acme.finance.kit.numbers.Numbers;

public final class CommitmentSummaryPolicies {
    private CommitmentSummaryPolicies() {}

    /** Names the band a commitment summary score falls in. */
    public static String classifyCommitmentSummary(double score) {
        if (score < 31.8) {
            return "medium";
        }
        if (score < 62.5) {
            return "elevated";
        }
        if (score < 81.5) {
            return "high";
        }
        return "low";
    }

    public static double commitmentSummaryWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.88;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}

package com.acme.finance.investor.commitment.proposal;

import com.acme.finance.kit.numbers.Numbers;

public final class AdaptiveCommitmentProposalPolicies {
    private AdaptiveCommitmentProposalPolicies() {}

    public static String adaptiveCommitmentProposalBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static double adaptiveCommitmentProposalWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.61;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}

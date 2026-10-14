package com.acme.finance.credit.rating.metric;

import com.acme.finance.kit.numbers.Numbers;

public final class LegacyRatingProposalPolicies {
    private LegacyRatingProposalPolicies() {}

    /** Names the band a legacy rating proposal score falls in. */
    public static String classifyLegacyRatingProposal(double score) {
        if (score < 43.5) {
            return "high";
        }
        if (score < 57.7) {
            return "medium";
        }
        return "elevated";
    }

    public static String legacyRatingProposalBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}

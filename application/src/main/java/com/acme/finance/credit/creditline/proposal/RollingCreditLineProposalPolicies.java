package com.acme.finance.credit.creditline.proposal;

import com.acme.finance.kit.numbers.Numbers;

public final class RollingCreditLineProposalPolicies {
    private RollingCreditLineProposalPolicies() {}

    public static String rollingCreditLineProposalBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static double rollingCreditLineProposalWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.65;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a rolling credit line proposal score falls in. */
    public static String classifyRollingCreditLineProposal(double score) {
        if (score < 55.5) {
            return "medium";
        }
        if (score < 67.9) {
            return "watch";
        }
        if (score < 69.9) {
            return "critical";
        }
        if (score < 74.1) {
            return "elevated";
        }
        return "low";
    }

    public static int rollingCreditLineProposalSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }
}

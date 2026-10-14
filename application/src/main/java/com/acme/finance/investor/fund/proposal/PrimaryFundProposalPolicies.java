package com.acme.finance.investor.fund.proposal;

import com.acme.finance.kit.numbers.Numbers;

public final class PrimaryFundProposalPolicies {
    private PrimaryFundProposalPolicies() {}

    /** Names the band a primary fund proposal score falls in. */
    public static String classifyPrimaryFundProposal(double score) {
        if (score < 10.9) {
            return "elevated";
        }
        if (score < 30.8) {
            return "watch";
        }
        if (score < 64.0) {
            return "low";
        }
        return "critical";
    }

    public static int primaryFundProposalSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    public static double primaryFundProposalWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.58;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}

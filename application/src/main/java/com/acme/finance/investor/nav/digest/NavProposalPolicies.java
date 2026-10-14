package com.acme.finance.investor.nav.digest;

import com.acme.finance.kit.numbers.Numbers;

public final class NavProposalPolicies {
    private NavProposalPolicies() {}

    public static int navProposalSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    public static String navProposalBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Names the band a nav proposal score falls in. */
    public static String classifyNavProposal(double score) {
        if (score < 5.5) {
            return "medium";
        }
        if (score < 20.2) {
            return "high";
        }
        if (score < 71.9) {
            return "watch";
        }
        if (score < 80.0) {
            return "ok";
        }
        return "low";
    }
}

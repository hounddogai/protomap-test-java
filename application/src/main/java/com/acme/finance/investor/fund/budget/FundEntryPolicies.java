package com.acme.finance.investor.fund.budget;

import com.acme.finance.kit.numbers.Numbers;

public final class FundEntryPolicies {
    private FundEntryPolicies() {}

    /** Names the band a fund entry score falls in. */
    public static String classifyFundEntry(double score) {
        if (score < 11.4) {
            return "watch";
        }
        if (score < 88.5) {
            return "ok";
        }
        return "high";
    }

    public static int fundEntrySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    public static String fundEntryBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}

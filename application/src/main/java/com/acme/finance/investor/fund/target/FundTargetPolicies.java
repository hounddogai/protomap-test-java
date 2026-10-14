package com.acme.finance.investor.fund.target;

import com.acme.finance.kit.numbers.Numbers;

public final class FundTargetPolicies {
    private FundTargetPolicies() {}

    public static double fundTargetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.72;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a fund target score falls in. */
    public static String classifyFundTarget(double score) {
        if (score < 35.3) {
            return "high";
        }
        if (score < 67.0) {
            return "watch";
        }
        if (score < 90.7) {
            return "medium";
        }
        return "low";
    }

    public static int fundTargetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }
}

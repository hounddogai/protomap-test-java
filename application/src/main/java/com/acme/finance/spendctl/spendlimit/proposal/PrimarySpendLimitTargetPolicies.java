package com.acme.finance.spendctl.spendlimit.proposal;

import com.acme.finance.kit.numbers.Numbers;

public final class PrimarySpendLimitTargetPolicies {
    private PrimarySpendLimitTargetPolicies() {}

    public static String primarySpendLimitTargetBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static int primarySpendLimitTargetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    /** Names the band a primary spend limit target score falls in. */
    public static String classifyPrimarySpendLimitTarget(double score) {
        if (score < 21.2) {
            return "elevated";
        }
        if (score < 47.9) {
            return "high";
        }
        if (score < 64.1) {
            return "watch";
        }
        if (score < 82.8) {
            return "minimal";
        }
        return "ok";
    }
}

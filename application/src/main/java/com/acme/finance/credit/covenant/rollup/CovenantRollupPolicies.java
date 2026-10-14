package com.acme.finance.credit.covenant.rollup;

import com.acme.finance.kit.numbers.Numbers;

public final class CovenantRollupPolicies {
    private CovenantRollupPolicies() {}

    public static int covenantRollupSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a covenant rollup score falls in. */
    public static String classifyCovenantRollup(double score) {
        if (score < 20.6) {
            return "high";
        }
        if (score < 64.5) {
            return "low";
        }
        return "elevated";
    }

    public static String covenantRollupBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}

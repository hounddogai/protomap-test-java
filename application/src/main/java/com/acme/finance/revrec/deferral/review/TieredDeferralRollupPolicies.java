package com.acme.finance.revrec.deferral.review;

import com.acme.finance.kit.numbers.Numbers;

public final class TieredDeferralRollupPolicies {
    private TieredDeferralRollupPolicies() {}

    public static String tieredDeferralRollupBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Names the band a tiered deferral rollup score falls in. */
    public static String classifyTieredDeferralRollup(double score) {
        if (score < 46.1) {
            return "high";
        }
        if (score < 63.8) {
            return "low";
        }
        if (score < 87.0) {
            return "ok";
        }
        return "medium";
    }
}

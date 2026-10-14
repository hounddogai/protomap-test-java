package com.acme.finance.fpna.variance.variancegroup;

import com.acme.finance.kit.numbers.Numbers;

public final class PrimaryVarianceGroupPolicies {
    private PrimaryVarianceGroupPolicies() {}

    /** Names the band a primary variance group score falls in. */
    public static String classifyPrimaryVarianceGroup(double score) {
        if (score < 54.5) {
            return "medium";
        }
        if (score < 95.2) {
            return "watch";
        }
        return "low";
    }

    public static String primaryVarianceGroupBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}

package com.acme.finance.leasing.renewal.tier;

import com.acme.finance.kit.numbers.Numbers;

public final class RenewalVariancePolicies {
    private RenewalVariancePolicies() {}

    /** Names the band a renewal variance score falls in. */
    public static String classifyRenewalVariance(double score) {
        if (score < 29.1) {
            return "minimal";
        }
        if (score < 87.0) {
            return "high";
        }
        return "low";
    }

    public static String renewalVarianceBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}

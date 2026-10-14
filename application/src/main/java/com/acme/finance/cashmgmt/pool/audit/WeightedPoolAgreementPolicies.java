package com.acme.finance.cashmgmt.pool.audit;

import com.acme.finance.kit.numbers.Numbers;

public final class WeightedPoolAgreementPolicies {
    private WeightedPoolAgreementPolicies() {}

    public static String weightedPoolAgreementBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Names the band a weighted pool agreement score falls in. */
    public static String classifyWeightedPoolAgreement(double score) {
        if (score < 9.0) {
            return "high";
        }
        if (score < 36.2) {
            return "minimal";
        }
        if (score < 51.9) {
            return "ok";
        }
        if (score < 67.4) {
            return "critical";
        }
        return "watch";
    }
}

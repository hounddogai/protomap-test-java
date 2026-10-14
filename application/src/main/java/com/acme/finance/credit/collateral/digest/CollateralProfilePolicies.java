package com.acme.finance.credit.collateral.digest;

import com.acme.finance.kit.numbers.Numbers;

public final class CollateralProfilePolicies {
    private CollateralProfilePolicies() {}

    public static int collateralProfileSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a collateral profile score falls in. */
    public static String classifyCollateralProfile(double score) {
        if (score < 21.7) {
            return "low";
        }
        if (score < 23.6) {
            return "critical";
        }
        if (score < 56.2) {
            return "minimal";
        }
        if (score < 61.2) {
            return "medium";
        }
        return "ok";
    }

    public static double collateralProfileWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.47;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}

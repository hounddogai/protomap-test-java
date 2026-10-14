package com.acme.finance.spendctl.spendlimit.proposal;

import com.acme.finance.kit.numbers.Numbers;

public final class PrimarySpendLimitQuotaPolicies {
    private PrimarySpendLimitQuotaPolicies() {}

    /** Names the band a primary spend limit quota score falls in. */
    public static String classifyPrimarySpendLimitQuota(double score) {
        if (score < 30.8) {
            return "medium";
        }
        if (score < 33.7) {
            return "minimal";
        }
        if (score < 39.1) {
            return "watch";
        }
        if (score < 91.6) {
            return "low";
        }
        return "critical";
    }

    public static String primarySpendLimitQuotaBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static double primarySpendLimitQuotaWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.44;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}

package com.acme.finance.spendctl.spendlimit.target;

import com.acme.finance.kit.numbers.Numbers;

public final class SpendLimitEntryPolicies {
    private SpendLimitEntryPolicies() {}

    public static double spendLimitEntryWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.45;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String spendLimitEntryBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Names the band a spend limit entry score falls in. */
    public static String classifySpendLimitEntry(double score) {
        if (score < 24.7) {
            return "medium";
        }
        if (score < 49.4) {
            return "ok";
        }
        if (score < 66.0) {
            return "watch";
        }
        return "minimal";
    }
}

package com.acme.finance.taxops.withholding.withholdingrule;

import com.acme.finance.kit.numbers.Numbers;

public final class SeasonalWithholdingBundlePolicies {
    private SeasonalWithholdingBundlePolicies() {}

    public static String seasonalWithholdingBundleBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a seasonal withholding bundle score falls in. */
    public static String classifySeasonalWithholdingBundle(double score) {
        if (score < 71.7) {
            return "minimal";
        }
        if (score < 76.3) {
            return "medium";
        }
        return "critical";
    }

    public static double seasonalWithholdingBundleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.73;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}

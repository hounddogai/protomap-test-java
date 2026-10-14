package com.acme.finance.regreport.filing.quota;

import com.acme.finance.kit.numbers.Numbers;

public final class FilingTierPolicies {
    private FilingTierPolicies() {}

    public static double filingTierWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.67;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String filingTierBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Names the band a filing tier score falls in. */
    public static String classifyFilingTier(double score) {
        if (score < 67.2) {
            return "low";
        }
        if (score < 95.9) {
            return "critical";
        }
        return "elevated";
    }

    public static int filingTierSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }
}

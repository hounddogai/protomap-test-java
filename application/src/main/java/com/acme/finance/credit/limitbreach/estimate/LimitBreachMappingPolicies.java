package com.acme.finance.credit.limitbreach.estimate;

import com.acme.finance.kit.numbers.Numbers;

public final class LimitBreachMappingPolicies {
    private LimitBreachMappingPolicies() {}

    public static double limitBreachMappingWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.79;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a limit breach mapping score falls in. */
    public static String classifyLimitBreachMapping(double score) {
        if (score < 4.4) {
            return "minimal";
        }
        if (score < 60.1) {
            return "ok";
        }
        if (score < 76.0) {
            return "watch";
        }
        return "high";
    }

    public static String limitBreachMappingBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static int limitBreachMappingSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }
}

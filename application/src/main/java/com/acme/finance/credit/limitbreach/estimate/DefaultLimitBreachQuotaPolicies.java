package com.acme.finance.credit.limitbreach.estimate;

import com.acme.finance.kit.numbers.Numbers;

public final class DefaultLimitBreachQuotaPolicies {
    private DefaultLimitBreachQuotaPolicies() {}

    /** Names the band a default limit breach quota score falls in. */
    public static String classifyDefaultLimitBreachQuota(double score) {
        if (score < 8.0) {
            return "minimal";
        }
        if (score < 45.7) {
            return "ok";
        }
        return "critical";
    }

    public static double defaultLimitBreachQuotaWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.11;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int defaultLimitBreachQuotaSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }
}

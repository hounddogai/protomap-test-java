package com.acme.finance.cashmgmt.forecast.template;

import com.acme.finance.kit.numbers.Numbers;

public final class ScheduledForecastDraftPolicies {
    private ScheduledForecastDraftPolicies() {}

    public static String scheduledForecastDraftBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a scheduled forecast draft score falls in. */
    public static String classifyScheduledForecastDraft(double score) {
        if (score < 13.1) {
            return "high";
        }
        if (score < 18.9) {
            return "watch";
        }
        if (score < 36.1) {
            return "low";
        }
        if (score < 37.7) {
            return "medium";
        }
        return "critical";
    }

    public static int scheduledForecastDraftSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }
}

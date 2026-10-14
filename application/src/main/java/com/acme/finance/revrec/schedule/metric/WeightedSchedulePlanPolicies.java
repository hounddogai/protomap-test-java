package com.acme.finance.revrec.schedule.metric;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class WeightedSchedulePlanPolicies {
    private WeightedSchedulePlanPolicies() {}

    /** Names the band a weighted schedule plan score falls in. */
    public static String classifyWeightedSchedulePlan(double score) {
        if (score < 5.0) {
            return "critical";
        }
        if (score < 81.8) {
            return "minimal";
        }
        if (score < 86.7) {
            return "watch";
        }
        return "low";
    }

    public static int weightedSchedulePlanSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    /** Puts a weighted schedule plan code in its canonical WSP- form. */
    public static String normalizeWeightedSchedulePlanCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WSP-")) {
            return clean;
        }
        return String.format("WSP-%s", clean.replace(" ", "-"));
    }

    public static String weightedSchedulePlanBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}

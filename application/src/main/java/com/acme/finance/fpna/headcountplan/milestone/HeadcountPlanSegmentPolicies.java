package com.acme.finance.fpna.headcountplan.milestone;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class HeadcountPlanSegmentPolicies {
    private HeadcountPlanSegmentPolicies() {}

    /** Names the band a headcount plan segment score falls in. */
    public static String classifyHeadcountPlanSegment(double score) {
        if (score < 48.4) {
            return "medium";
        }
        if (score < 57.8) {
            return "elevated";
        }
        return "low";
    }

    /** Puts a headcount plan segment code in its canonical HPS- form. */
    public static String normalizeHeadcountPlanSegmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("HPS-")) {
            return clean;
        }
        return String.format("HPS-%s", clean.replace(" ", "-"));
    }

    public static int headcountPlanSegmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    public static double headcountPlanSegmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.85;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}

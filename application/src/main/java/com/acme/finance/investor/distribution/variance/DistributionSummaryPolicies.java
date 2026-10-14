package com.acme.finance.investor.distribution.variance;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class DistributionSummaryPolicies {
    private DistributionSummaryPolicies() {}

    /** Names the band a distribution summary score falls in. */
    public static String classifyDistributionSummary(double score) {
        if (score < 12.5) {
            return "watch";
        }
        if (score < 22.2) {
            return "medium";
        }
        if (score < 36.7) {
            return "critical";
        }
        if (score < 88.7) {
            return "high";
        }
        return "ok";
    }

    public static double distributionSummaryWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.36;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a distribution summary code in its canonical DS- form. */
    public static String normalizeDistributionSummaryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DS-")) {
            return clean;
        }
        return String.format("DS-%s", clean.replace(" ", "-"));
    }

    public static int distributionSummarySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }
}

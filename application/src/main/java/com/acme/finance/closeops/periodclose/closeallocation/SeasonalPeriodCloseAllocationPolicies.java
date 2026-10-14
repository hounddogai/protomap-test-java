package com.acme.finance.closeops.periodclose.closeallocation;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class SeasonalPeriodCloseAllocationPolicies {
    private SeasonalPeriodCloseAllocationPolicies() {}

    public static double seasonalPeriodCloseAllocationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.7;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a seasonal period close allocation score falls in. */
    public static String classifySeasonalPeriodCloseAllocation(double score) {
        if (score < 29.2) {
            return "elevated";
        }
        if (score < 40.6) {
            return "ok";
        }
        if (score < 51.5) {
            return "high";
        }
        if (score < 91.5) {
            return "minimal";
        }
        return "medium";
    }

    public static int seasonalPeriodCloseAllocationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    /** Puts a seasonal period close allocation code in its canonical SPCA- form. */
    public static String normalizeSeasonalPeriodCloseAllocationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SPCA-")) {
            return clean;
        }
        return String.format("SPCA-%s", clean.replace(" ", "-"));
    }
}

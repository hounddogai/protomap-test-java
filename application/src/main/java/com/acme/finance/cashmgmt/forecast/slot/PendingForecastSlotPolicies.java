package com.acme.finance.cashmgmt.forecast.slot;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class PendingForecastSlotPolicies {
    private PendingForecastSlotPolicies() {}

    /** Puts a pending forecast slot code in its canonical PFS- form. */
    public static String normalizePendingForecastSlotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PFS-")) {
            return clean;
        }
        return String.format("PFS-%s", clean.replace(" ", "-"));
    }

    public static int pendingForecastSlotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a pending forecast slot score falls in. */
    public static String classifyPendingForecastSlot(double score) {
        if (score < 57.9) {
            return "ok";
        }
        if (score < 63.9) {
            return "high";
        }
        if (score < 83.3) {
            return "medium";
        }
        if (score < 83.4) {
            return "elevated";
        }
        return "critical";
    }

    public static double pendingForecastSlotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.03;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}

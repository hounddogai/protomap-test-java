package com.acme.finance.cashmgmt.sweep.checkpoint;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class SweepQuotaPolicies {
    private SweepQuotaPolicies() {}

    public static int sweepQuotaSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a sweep quota score falls in. */
    public static String classifySweepQuota(double score) {
        if (score < 47.6) {
            return "ok";
        }
        if (score < 72.2) {
            return "medium";
        }
        return "watch";
    }

    /** Puts a sweep quota code in its canonical SQ- form. */
    public static String normalizeSweepQuotaCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SQ-")) {
            return clean;
        }
        return String.format("SQ-%s", clean.replace(" ", "-"));
    }

    public static double sweepQuotaWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.28;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}

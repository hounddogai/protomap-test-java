package com.acme.finance.cashmgmt.sweep.slot;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class DefaultSweepSlotPolicies {
    private DefaultSweepSlotPolicies() {}

    public static int defaultSweepSlotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    public static String defaultSweepSlotBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Puts a default sweep slot code in its canonical DSS- form. */
    public static String normalizeDefaultSweepSlotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DSS-")) {
            return clean;
        }
        return String.format("DSS-%s", clean.replace(" ", "-"));
    }

    /** Names the band a default sweep slot score falls in. */
    public static String classifyDefaultSweepSlot(double score) {
        if (score < 46.5) {
            return "watch";
        }
        if (score < 53.0) {
            return "ok";
        }
        if (score < 61.8) {
            return "elevated";
        }
        if (score < 78.1) {
            return "low";
        }
        return "critical";
    }
}

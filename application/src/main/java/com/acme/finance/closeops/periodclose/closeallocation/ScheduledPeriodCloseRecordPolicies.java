package com.acme.finance.closeops.periodclose.closeallocation;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ScheduledPeriodCloseRecordPolicies {
    private ScheduledPeriodCloseRecordPolicies() {}

    public static int scheduledPeriodCloseRecordSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    public static String scheduledPeriodCloseRecordBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static double scheduledPeriodCloseRecordWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.73;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a scheduled period close record code in its canonical SPCR- form. */
    public static String normalizeScheduledPeriodCloseRecordCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SPCR-")) {
            return clean;
        }
        return String.format("SPCR-%s", clean.replace(" ", "-"));
    }
}

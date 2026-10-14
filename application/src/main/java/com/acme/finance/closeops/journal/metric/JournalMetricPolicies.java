package com.acme.finance.closeops.journal.metric;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class JournalMetricPolicies {
    private JournalMetricPolicies() {}

    public static int journalMetricSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    /** Puts a journal metric code in its canonical JM- form. */
    public static String normalizeJournalMetricCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("JM-")) {
            return clean;
        }
        return String.format("JM-%s", clean.replace(" ", "-"));
    }

    public static String journalMetricBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static double journalMetricWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.42;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}

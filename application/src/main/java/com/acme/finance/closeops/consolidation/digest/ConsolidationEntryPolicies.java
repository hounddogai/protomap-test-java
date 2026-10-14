package com.acme.finance.closeops.consolidation.digest;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ConsolidationEntryPolicies {
    private ConsolidationEntryPolicies() {}

    public static int consolidationEntrySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    public static String consolidationEntryBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Puts a consolidation entry code in its canonical CE- form. */
    public static String normalizeConsolidationEntryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CE-")) {
            return clean;
        }
        return String.format("CE-%s", clean.replace(" ", "-"));
    }

    /** Names the band a consolidation entry score falls in. */
    public static String classifyConsolidationEntry(double score) {
        if (score < 20.8) {
            return "watch";
        }
        if (score < 67.1) {
            return "ok";
        }
        return "high";
    }
}

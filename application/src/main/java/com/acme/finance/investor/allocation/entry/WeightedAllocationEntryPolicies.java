package com.acme.finance.investor.allocation.entry;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class WeightedAllocationEntryPolicies {
    private WeightedAllocationEntryPolicies() {}

    /** Names the band a weighted allocation entry score falls in. */
    public static String classifyWeightedAllocationEntry(double score) {
        if (score < 38.9) {
            return "ok";
        }
        if (score < 63.2) {
            return "high";
        }
        return "critical";
    }

    public static String weightedAllocationEntryBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Puts a weighted allocation entry code in its canonical WAE- form. */
    public static String normalizeWeightedAllocationEntryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WAE-")) {
            return clean;
        }
        return String.format("WAE-%s", clean.replace(" ", "-"));
    }
}

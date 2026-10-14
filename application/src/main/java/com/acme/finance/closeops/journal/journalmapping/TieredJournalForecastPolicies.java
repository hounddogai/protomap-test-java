package com.acme.finance.closeops.journal.journalmapping;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class TieredJournalForecastPolicies {
    private TieredJournalForecastPolicies() {}

    public static String tieredJournalForecastBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static double tieredJournalForecastWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.88;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a tiered journal forecast score falls in. */
    public static String classifyTieredJournalForecast(double score) {
        if (score < 75.6) {
            return "ok";
        }
        if (score < 84.1) {
            return "elevated";
        }
        return "watch";
    }

    /** Puts a tiered journal forecast code in its canonical TJF- form. */
    public static String normalizeTieredJournalForecastCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TJF-")) {
            return clean;
        }
        return String.format("TJF-%s", clean.replace(" ", "-"));
    }
}

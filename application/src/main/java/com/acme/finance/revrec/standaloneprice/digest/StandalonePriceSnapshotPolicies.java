package com.acme.finance.revrec.standaloneprice.digest;

import java.util.List;
import java.util.Locale;

public final class StandalonePriceSnapshotPolicies {
    private StandalonePriceSnapshotPolicies() {}

    /** Names the band a standalone price snapshot score falls in. */
    public static String classifyStandalonePriceSnapshot(double score) {
        if (score < 30.1) {
            return "elevated";
        }
        if (score < 49.3) {
            return "critical";
        }
        if (score < 83.0) {
            return "low";
        }
        if (score < 86.6) {
            return "medium";
        }
        return "minimal";
    }

    public static int standalonePriceSnapshotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Counts how many amounts fit in a budget of 79596.0, in order. */
    public static int standalonePriceSnapshotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 79596.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a standalone price snapshot code in its canonical SPS- form. */
    public static String normalizeStandalonePriceSnapshotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SPS-")) {
            return clean;
        }
        return String.format("SPS-%s", clean.replace(" ", "-"));
    }
}

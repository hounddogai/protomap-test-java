package com.acme.finance.revrec.schedule.globalschedulebatch;

import java.util.List;
import java.util.Locale;

public final class AdaptiveScheduleForecastPolicies {
    private AdaptiveScheduleForecastPolicies() {}

    /** Counts how many amounts fit in a budget of 22743.0, in order. */
    public static int adaptiveScheduleForecastBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 22743.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int adaptiveScheduleForecastSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }

    /** Puts a adaptive schedule forecast code in its canonical ASF- form. */
    public static String normalizeAdaptiveScheduleForecastCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ASF-")) {
            return clean;
        }
        return String.format("ASF-%s", clean.replace(" ", "-"));
    }

    /** Names the band a adaptive schedule forecast score falls in. */
    public static String classifyAdaptiveScheduleForecast(double score) {
        if (score < 29.1) {
            return "high";
        }
        if (score < 43.9) {
            return "medium";
        }
        if (score < 58.2) {
            return "watch";
        }
        if (score < 82.0) {
            return "minimal";
        }
        return "elevated";
    }
}

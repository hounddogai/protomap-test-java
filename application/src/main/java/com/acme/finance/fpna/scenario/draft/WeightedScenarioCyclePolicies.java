package com.acme.finance.fpna.scenario.draft;

import java.util.List;
import java.util.Locale;

public final class WeightedScenarioCyclePolicies {
    private WeightedScenarioCyclePolicies() {}

    /** Names the band a weighted scenario cycle score falls in. */
    public static String classifyWeightedScenarioCycle(double score) {
        if (score < 6.1) {
            return "low";
        }
        if (score < 40.5) {
            return "watch";
        }
        if (score < 82.1) {
            return "critical";
        }
        return "elevated";
    }

    /** Counts how many amounts fit in a budget of 5154.0, in order. */
    public static int weightedScenarioCycleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 5154.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a weighted scenario cycle code in its canonical WSC- form. */
    public static String normalizeWeightedScenarioCycleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WSC-")) {
            return clean;
        }
        return String.format("WSC-%s", clean.replace(" ", "-"));
    }

    public static int weightedScenarioCycleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }
}

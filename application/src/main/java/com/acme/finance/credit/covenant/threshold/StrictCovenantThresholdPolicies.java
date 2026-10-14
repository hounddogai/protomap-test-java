package com.acme.finance.credit.covenant.threshold;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class StrictCovenantThresholdPolicies {
    private StrictCovenantThresholdPolicies() {}

    /** Puts a strict covenant threshold code in its canonical SCT- form. */
    public static String normalizeStrictCovenantThresholdCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SCT-")) {
            return clean;
        }
        return String.format("SCT-%s", clean.replace(" ", "-"));
    }

    public static double strictCovenantThresholdWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.69;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a strict covenant threshold score falls in. */
    public static String classifyStrictCovenantThreshold(double score) {
        if (score < 1.7) {
            return "high";
        }
        if (score < 17.9) {
            return "elevated";
        }
        if (score < 56.0) {
            return "low";
        }
        return "medium";
    }

    /** Counts how many amounts fit in a budget of 56498.0, in order. */
    public static int strictCovenantThresholdBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 56498.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

package com.acme.finance.regreport.filing.tier;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class StrictFilingRequestPolicies {
    private StrictFilingRequestPolicies() {}

    public static double strictFilingRequestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.29;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 10432.0, in order. */
    public static int strictFilingRequestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 10432.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a strict filing request score falls in. */
    public static String classifyStrictFilingRequest(double score) {
        if (score < 25.8) {
            return "high";
        }
        if (score < 28.1) {
            return "minimal";
        }
        if (score < 93.8) {
            return "ok";
        }
        return "elevated";
    }

    /** Puts a strict filing request code in its canonical SFR- form. */
    public static String normalizeStrictFilingRequestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SFR-")) {
            return clean;
        }
        return String.format("SFR-%s", clean.replace(" ", "-"));
    }
}

package com.acme.finance.cashmgmt.forecast.agreement;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class AdaptiveForecastBatchPolicies {
    private AdaptiveForecastBatchPolicies() {}

    /** Puts a adaptive forecast batch code in its canonical AFB- form. */
    public static String normalizeAdaptiveForecastBatchCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AFB-")) {
            return clean;
        }
        return String.format("AFB-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 16121.0, in order. */
    public static int adaptiveForecastBatchBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 16121.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a adaptive forecast batch score falls in. */
    public static String classifyAdaptiveForecastBatch(double score) {
        if (score < 29.1) {
            return "high";
        }
        if (score < 74.0) {
            return "watch";
        }
        return "low";
    }

    public static double adaptiveForecastBatchWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.77;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}

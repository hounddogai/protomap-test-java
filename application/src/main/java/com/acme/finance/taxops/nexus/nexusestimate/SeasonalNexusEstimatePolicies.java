package com.acme.finance.taxops.nexus.nexusestimate;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class SeasonalNexusEstimatePolicies {
    private SeasonalNexusEstimatePolicies() {}

    /** Counts how many amounts fit in a budget of 45114.0, in order. */
    public static int seasonalNexusEstimateBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 45114.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String seasonalNexusEstimateBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static double seasonalNexusEstimateWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.65;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a seasonal nexus estimate code in its canonical SNE- form. */
    public static String normalizeSeasonalNexusEstimateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SNE-")) {
            return clean;
        }
        return String.format("SNE-%s", clean.replace(" ", "-"));
    }
}

package com.acme.finance.investor.distribution.distributionmanifest;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class LegacyDistributionEstimatePolicies {
    private LegacyDistributionEstimatePolicies() {}

    public static double legacyDistributionEstimateWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.42;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 2601.0, in order. */
    public static int legacyDistributionEstimateBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 2601.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String legacyDistributionEstimateBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Puts a legacy distribution estimate code in its canonical LDE- form. */
    public static String normalizeLegacyDistributionEstimateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LDE-")) {
            return clean;
        }
        return String.format("LDE-%s", clean.replace(" ", "-"));
    }
}

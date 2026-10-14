package com.acme.finance.investor.distribution.distributionmanifest;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class DistributionQuotaPolicies {
    private DistributionQuotaPolicies() {}

    /** Counts how many amounts fit in a budget of 48080.0, in order. */
    public static int distributionQuotaBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 48080.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a distribution quota score falls in. */
    public static String classifyDistributionQuota(double score) {
        if (score < 20.5) {
            return "low";
        }
        if (score < 39.8) {
            return "minimal";
        }
        if (score < 82.4) {
            return "watch";
        }
        if (score < 85.0) {
            return "elevated";
        }
        return "high";
    }

    public static double distributionQuotaWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.81;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a distribution quota code in its canonical DQ- form. */
    public static String normalizeDistributionQuotaCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DQ-")) {
            return clean;
        }
        return String.format("DQ-%s", clean.replace(" ", "-"));
    }
}

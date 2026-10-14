package com.acme.finance.cashmgmt.sweep.bundle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class SweepClaimPolicies {
    private SweepClaimPolicies() {}

    /** Counts how many amounts fit in a budget of 12829.0, in order. */
    public static int sweepClaimBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 12829.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double sweepClaimWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.46;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a sweep claim score falls in. */
    public static String classifySweepClaim(double score) {
        if (score < 26.1) {
            return "watch";
        }
        if (score < 27.3) {
            return "medium";
        }
        if (score < 50.0) {
            return "low";
        }
        if (score < 78.4) {
            return "minimal";
        }
        return "critical";
    }

    /** Puts a sweep claim code in its canonical SC- form. */
    public static String normalizeSweepClaimCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SC-")) {
            return clean;
        }
        return String.format("SC-%s", clean.replace(" ", "-"));
    }
}

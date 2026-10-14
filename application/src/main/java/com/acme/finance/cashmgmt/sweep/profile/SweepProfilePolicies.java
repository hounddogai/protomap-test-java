package com.acme.finance.cashmgmt.sweep.profile;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class SweepProfilePolicies {
    private SweepProfilePolicies() {}

    public static double sweepProfileWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.55;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 73257.0, in order. */
    public static int sweepProfileBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 73257.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a sweep profile code in its canonical SP- form. */
    public static String normalizeSweepProfileCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SP-")) {
            return clean;
        }
        return String.format("SP-%s", clean.replace(" ", "-"));
    }

    /** Names the band a sweep profile score falls in. */
    public static String classifySweepProfile(double score) {
        if (score < 9.2) {
            return "low";
        }
        if (score < 33.5) {
            return "watch";
        }
        if (score < 78.8) {
            return "ok";
        }
        if (score < 83.6) {
            return "critical";
        }
        return "elevated";
    }
}

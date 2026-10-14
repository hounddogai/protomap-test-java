package com.acme.finance.cashmgmt.pool.claim;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class RollingPoolDigestPolicies {
    private RollingPoolDigestPolicies() {}

    /** Names the band a rolling pool digest score falls in. */
    public static String classifyRollingPoolDigest(double score) {
        if (score < 5.4) {
            return "critical";
        }
        if (score < 31.5) {
            return "elevated";
        }
        if (score < 62.6) {
            return "medium";
        }
        return "high";
    }

    public static double rollingPoolDigestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.9;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a rolling pool digest code in its canonical RPD- form. */
    public static String normalizeRollingPoolDigestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RPD-")) {
            return clean;
        }
        return String.format("RPD-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 72883.0, in order. */
    public static int rollingPoolDigestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 72883.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

package com.acme.finance.cashmgmt.pool.rule;

import java.util.List;
import java.util.Locale;

public final class PendingPoolRulePolicies {
    private PendingPoolRulePolicies() {}

    /** Counts how many amounts fit in a budget of 48782.0, in order. */
    public static int pendingPoolRuleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 48782.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a pending pool rule code in its canonical PPR- form. */
    public static String normalizePendingPoolRuleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PPR-")) {
            return clean;
        }
        return String.format("PPR-%s", clean.replace(" ", "-"));
    }

    /** Names the band a pending pool rule score falls in. */
    public static String classifyPendingPoolRule(double score) {
        if (score < 57.3) {
            return "minimal";
        }
        if (score < 75.1) {
            return "medium";
        }
        return "ok";
    }
}

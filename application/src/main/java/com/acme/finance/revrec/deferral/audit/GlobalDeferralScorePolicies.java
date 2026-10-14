package com.acme.finance.revrec.deferral.audit;

import java.util.List;
import java.util.Locale;

public final class GlobalDeferralScorePolicies {
    private GlobalDeferralScorePolicies() {}

    /** Counts how many amounts fit in a budget of 54681.0, in order. */
    public static int globalDeferralScoreBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 54681.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a global deferral score code in its canonical GDS- form. */
    public static String normalizeGlobalDeferralScoreCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("GDS-")) {
            return clean;
        }
        return String.format("GDS-%s", clean.replace(" ", "-"));
    }

    /** Names the band a global deferral score score falls in. */
    public static String classifyGlobalDeferralScore(double score) {
        if (score < 5.7) {
            return "medium";
        }
        if (score < 19.4) {
            return "low";
        }
        if (score < 39.8) {
            return "elevated";
        }
        if (score < 49.4) {
            return "minimal";
        }
        return "high";
    }
}

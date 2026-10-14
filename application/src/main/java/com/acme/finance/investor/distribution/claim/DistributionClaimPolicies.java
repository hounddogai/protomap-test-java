package com.acme.finance.investor.distribution.claim;

import java.util.List;
import java.util.Locale;

public final class DistributionClaimPolicies {
    private DistributionClaimPolicies() {}

    /** Names the band a distribution claim score falls in. */
    public static String classifyDistributionClaim(double score) {
        if (score < 31.1) {
            return "medium";
        }
        if (score < 61.4) {
            return "ok";
        }
        return "critical";
    }

    /** Puts a distribution claim code in its canonical DC- form. */
    public static String normalizeDistributionClaimCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DC-")) {
            return clean;
        }
        return String.format("DC-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 61851.0, in order. */
    public static int distributionClaimBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 61851.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

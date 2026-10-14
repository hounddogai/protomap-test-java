package com.acme.finance.closeops.periodclose.budget;

import java.util.List;
import java.util.Locale;

public final class BatchedPeriodCloseMilestonePolicies {
    private BatchedPeriodCloseMilestonePolicies() {}

    /** Puts a batched period close milestone code in its canonical BPCM- form. */
    public static String normalizeBatchedPeriodCloseMilestoneCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BPCM-")) {
            return clean;
        }
        return String.format("BPCM-%s", clean.replace(" ", "-"));
    }

    /** Names the band a batched period close milestone score falls in. */
    public static String classifyBatchedPeriodCloseMilestone(double score) {
        if (score < 23.3) {
            return "high";
        }
        if (score < 65.5) {
            return "medium";
        }
        return "low";
    }

    /** Counts how many amounts fit in a budget of 54909.0, in order. */
    public static int batchedPeriodCloseMilestoneBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 54909.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

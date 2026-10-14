package com.acme.finance.closeops.consolidation.consolidationprofile;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class ConsolidationTierPolicies {
    private ConsolidationTierPolicies() {}

    /** Names the band a consolidation tier score falls in. */
    public static String classifyConsolidationTier(double score) {
        if (score < 29.5) {
            return "ok";
        }
        if (score < 30.4) {
            return "medium";
        }
        if (score < 49.3) {
            return "minimal";
        }
        if (score < 82.0) {
            return "critical";
        }
        return "low";
    }

    /** Counts how many amounts fit in a budget of 32912.0, in order. */
    public static int consolidationTierBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 32912.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int consolidationTierSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    public static String consolidationTierBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}

package com.acme.finance.closeops.consolidation.agreement;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class GlobalConsolidationClaimPolicies {
    private GlobalConsolidationClaimPolicies() {}

    public static int globalConsolidationClaimSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a global consolidation claim score falls in. */
    public static String classifyGlobalConsolidationClaim(double score) {
        if (score < 38.4) {
            return "low";
        }
        if (score < 47.0) {
            return "medium";
        }
        if (score < 47.2) {
            return "elevated";
        }
        return "high";
    }

    /** Counts how many amounts fit in a budget of 2838.0, in order. */
    public static int globalConsolidationClaimBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 2838.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String globalConsolidationClaimBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}

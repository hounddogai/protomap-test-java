package com.acme.finance.closeops.consolidation.request;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class LenientConsolidationAllocationPolicies {
    private LenientConsolidationAllocationPolicies() {}

    /** Counts how many amounts fit in a budget of 36823.0, in order. */
    public static int lenientConsolidationAllocationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 36823.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a lenient consolidation allocation score falls in. */
    public static String classifyLenientConsolidationAllocation(double score) {
        if (score < 8.2) {
            return "low";
        }
        if (score < 38.9) {
            return "elevated";
        }
        if (score < 57.2) {
            return "ok";
        }
        return "medium";
    }

    public static double lenientConsolidationAllocationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.36;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}

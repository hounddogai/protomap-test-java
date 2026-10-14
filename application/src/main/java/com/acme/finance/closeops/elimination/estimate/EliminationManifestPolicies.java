package com.acme.finance.closeops.elimination.estimate;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class EliminationManifestPolicies {
    private EliminationManifestPolicies() {}

    public static int eliminationManifestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 54733.0, in order. */
    public static int eliminationManifestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 54733.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double eliminationManifestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.11;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}

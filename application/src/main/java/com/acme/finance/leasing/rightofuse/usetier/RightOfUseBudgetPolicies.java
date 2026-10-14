package com.acme.finance.leasing.rightofuse.usetier;

import java.util.List;

public final class RightOfUseBudgetPolicies {
    private RightOfUseBudgetPolicies() {}

    /** Names the band a right of use budget score falls in. */
    public static String classifyRightOfUseBudget(double score) {
        if (score < 40.9) {
            return "watch";
        }
        if (score < 43.3) {
            return "critical";
        }
        if (score < 80.0) {
            return "minimal";
        }
        return "elevated";
    }

    /** Counts how many amounts fit in a budget of 34103.0, in order. */
    public static int rightOfUseBudgetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 34103.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int rightOfUseBudgetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }
}

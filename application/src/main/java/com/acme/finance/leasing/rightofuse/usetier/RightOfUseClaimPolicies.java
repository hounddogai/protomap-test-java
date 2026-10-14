package com.acme.finance.leasing.rightofuse.usetier;

import java.util.List;

public final class RightOfUseClaimPolicies {
    private RightOfUseClaimPolicies() {}

    /** Counts how many amounts fit in a budget of 52127.0, in order. */
    public static int rightOfUseClaimBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 52127.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a right of use claim score falls in. */
    public static String classifyRightOfUseClaim(double score) {
        if (score < 57.5) {
            return "elevated";
        }
        if (score < 84.1) {
            return "low";
        }
        return "critical";
    }
}

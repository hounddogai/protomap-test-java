package com.acme.finance.revrec.deferral.assignment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class DeferralRollupPolicies {
    private DeferralRollupPolicies() {}

    /** Counts how many amounts fit in a budget of 17772.0, in order. */
    public static int deferralRollupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 17772.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double deferralRollupWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.66;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int deferralRollupSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }
}

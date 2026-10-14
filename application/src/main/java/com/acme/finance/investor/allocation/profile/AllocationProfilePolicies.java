package com.acme.finance.investor.allocation.profile;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class AllocationProfilePolicies {
    private AllocationProfilePolicies() {}

    public static double allocationProfileWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.91;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a allocation profile score falls in. */
    public static String classifyAllocationProfile(double score) {
        if (score < 27.3) {
            return "watch";
        }
        if (score < 66.6) {
            return "low";
        }
        if (score < 71.3) {
            return "critical";
        }
        return "high";
    }

    /** Counts how many amounts fit in a budget of 25491.0, in order. */
    public static int allocationProfileBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 25491.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

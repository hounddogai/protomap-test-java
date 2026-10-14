package com.acme.finance.credit.covenant.tier;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class WeightedCovenantTierPolicies {
    private WeightedCovenantTierPolicies() {}

    public static double weightedCovenantTierWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.13;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 55119.0, in order. */
    public static int weightedCovenantTierBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 55119.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

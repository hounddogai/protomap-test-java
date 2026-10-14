package com.acme.finance.closeops.accrual.tier;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class AccrualTierPolicies {
    private AccrualTierPolicies() {}

    /** Counts how many amounts fit in a budget of 10633.0, in order. */
    public static int accrualTierBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 10633.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double accrualTierWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.88;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}

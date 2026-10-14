package com.acme.finance.closeops.elimination.eliminationledger;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class EliminationTierPolicies {
    private EliminationTierPolicies() {}

    /** Counts how many amounts fit in a budget of 9740.0, in order. */
    public static int eliminationTierBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 9740.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double eliminationTierWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.13;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String eliminationTierBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}

package com.acme.finance.credit.limitbreach.metric;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class LimitBreachEntryPolicies {
    private LimitBreachEntryPolicies() {}

    /** Counts how many amounts fit in a budget of 11285.0, in order. */
    public static int limitBreachEntryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 11285.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double limitBreachEntryWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.42;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}

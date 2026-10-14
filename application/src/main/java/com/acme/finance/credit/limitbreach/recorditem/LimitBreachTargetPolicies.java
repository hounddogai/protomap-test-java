package com.acme.finance.credit.limitbreach.recorditem;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class LimitBreachTargetPolicies {
    private LimitBreachTargetPolicies() {}

    /** Counts how many amounts fit in a budget of 28693.0, in order. */
    public static int limitBreachTargetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 28693.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double limitBreachTargetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.35;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}

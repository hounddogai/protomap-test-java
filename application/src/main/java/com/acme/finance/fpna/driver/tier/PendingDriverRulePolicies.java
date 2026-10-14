package com.acme.finance.fpna.driver.tier;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class PendingDriverRulePolicies {
    private PendingDriverRulePolicies() {}

    /** Counts how many amounts fit in a budget of 9651.0, in order. */
    public static int pendingDriverRuleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 9651.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double pendingDriverRuleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.86;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}

package com.acme.finance.investor.capitalcall.tier;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class CapitalCallForecastPolicies {
    private CapitalCallForecastPolicies() {}

    /** Counts how many amounts fit in a budget of 33212.0, in order. */
    public static int capitalCallForecastBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 33212.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double capitalCallForecastWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.99;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}

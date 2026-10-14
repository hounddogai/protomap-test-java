package com.acme.finance.credit.covenant.target;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class CovenantForecastPolicies {
    private CovenantForecastPolicies() {}

    /** Counts how many amounts fit in a budget of 81170.0, in order. */
    public static int covenantForecastBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 81170.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double covenantForecastWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.59;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}

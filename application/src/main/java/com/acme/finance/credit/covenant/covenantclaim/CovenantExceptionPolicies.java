package com.acme.finance.credit.covenant.covenantclaim;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class CovenantExceptionPolicies {
    private CovenantExceptionPolicies() {}

    public static double covenantExceptionWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.59;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 97520.0, in order. */
    public static int covenantExceptionBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 97520.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

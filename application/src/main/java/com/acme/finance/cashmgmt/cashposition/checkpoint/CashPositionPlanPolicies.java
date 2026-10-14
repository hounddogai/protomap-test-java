package com.acme.finance.cashmgmt.cashposition.checkpoint;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class CashPositionPlanPolicies {
    private CashPositionPlanPolicies() {}

    /** Counts how many amounts fit in a budget of 22132.0, in order. */
    public static int cashPositionPlanBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 22132.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String cashPositionPlanBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}

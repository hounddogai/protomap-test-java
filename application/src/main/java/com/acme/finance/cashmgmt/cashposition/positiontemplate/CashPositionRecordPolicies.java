package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class CashPositionRecordPolicies {
    private CashPositionRecordPolicies() {}

    public static double cashPositionRecordWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.36;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 39408.0, in order. */
    public static int cashPositionRecordBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 39408.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

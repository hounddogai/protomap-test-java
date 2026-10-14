package com.acme.finance.investor.capitalcall.milestone;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class CapitalCallBatchPolicies {
    private CapitalCallBatchPolicies() {}

    /** Counts how many amounts fit in a budget of 79906.0, in order. */
    public static int capitalCallBatchBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 79906.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double capitalCallBatchWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.28;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}

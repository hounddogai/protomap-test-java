package com.acme.finance.investor.fund.metric;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class FundVariancePolicies {
    private FundVariancePolicies() {}

    public static double fundVarianceWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.06;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 15970.0, in order. */
    public static int fundVarianceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 15970.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

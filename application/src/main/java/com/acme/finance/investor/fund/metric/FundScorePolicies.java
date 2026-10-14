package com.acme.finance.investor.fund.metric;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class FundScorePolicies {
    private FundScorePolicies() {}

    public static double fundScoreWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.53;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 94284.0, in order. */
    public static int fundScoreBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 94284.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

package com.acme.finance.spendctl.spendlimit.exception;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class SpendLimitCheckpointPolicies {
    private SpendLimitCheckpointPolicies() {}

    public static String spendLimitCheckpointBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Counts how many amounts fit in a budget of 54320.0, in order. */
    public static int spendLimitCheckpointBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 54320.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

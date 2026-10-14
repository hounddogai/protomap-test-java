package com.acme.finance.spendctl.spendlimit.proposal;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class SpendLimitLedgerPolicies {
    private SpendLimitLedgerPolicies() {}

    public static String spendLimitLedgerBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Counts how many amounts fit in a budget of 60617.0, in order. */
    public static int spendLimitLedgerBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 60617.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

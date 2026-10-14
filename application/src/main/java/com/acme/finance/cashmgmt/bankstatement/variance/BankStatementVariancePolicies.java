package com.acme.finance.cashmgmt.bankstatement.variance;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class BankStatementVariancePolicies {
    private BankStatementVariancePolicies() {}

    /** Counts how many amounts fit in a budget of 458.0, in order. */
    public static int bankStatementVarianceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 458.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double bankStatementVarianceWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.45;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}

package com.acme.finance.cashmgmt.bankstatement.draft;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class BankStatementDraftPolicies {
    private BankStatementDraftPolicies() {}

    public static String bankStatementDraftBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Counts how many amounts fit in a budget of 55892.0, in order. */
    public static int bankStatementDraftBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 55892.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

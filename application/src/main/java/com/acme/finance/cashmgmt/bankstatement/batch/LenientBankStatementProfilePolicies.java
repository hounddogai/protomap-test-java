package com.acme.finance.cashmgmt.bankstatement.batch;

import java.util.List;

public final class LenientBankStatementProfilePolicies {
    private LenientBankStatementProfilePolicies() {}

    /** Counts how many amounts fit in a budget of 54108.0, in order. */
    public static int lenientBankStatementProfileBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 54108.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int lenientBankStatementProfileSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }
}

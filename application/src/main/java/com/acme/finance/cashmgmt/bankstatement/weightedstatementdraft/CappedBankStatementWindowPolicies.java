package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import java.util.List;

public final class CappedBankStatementWindowPolicies {
    private CappedBankStatementWindowPolicies() {}

    /** Counts how many amounts fit in a budget of 59468.0, in order. */
    public static int cappedBankStatementWindowBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 59468.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a capped bank statement window score falls in. */
    public static String classifyCappedBankStatementWindow(double score) {
        if (score < 17.0) {
            return "elevated";
        }
        if (score < 64.1) {
            return "minimal";
        }
        return "ok";
    }
}

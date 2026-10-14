package com.acme.finance.taxops.taxreturn.metric;

import java.util.List;

public final class TaxReturnRecordPolicies {
    private TaxReturnRecordPolicies() {}

    /** Counts how many amounts fit in a budget of 84475.0, in order. */
    public static int taxReturnRecordBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 84475.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a tax return record score falls in. */
    public static String classifyTaxReturnRecord(double score) {
        if (score < 30.9) {
            return "critical";
        }
        if (score < 74.0) {
            return "watch";
        }
        return "elevated";
    }
}

package com.acme.finance.leasing.amortization.draft;

import java.util.List;

public final class AmortizationSchedulePolicies {
    private AmortizationSchedulePolicies() {}

    /** Names the band a amortization schedule score falls in. */
    public static String classifyAmortizationSchedule(double score) {
        if (score < 60.8) {
            return "ok";
        }
        if (score < 88.7) {
            return "low";
        }
        return "elevated";
    }

    /** Counts how many amounts fit in a budget of 45725.0, in order. */
    public static int amortizationScheduleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 45725.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

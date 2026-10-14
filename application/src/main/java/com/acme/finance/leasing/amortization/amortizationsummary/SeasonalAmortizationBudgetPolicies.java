package com.acme.finance.leasing.amortization.amortizationsummary;

import java.util.List;

public final class SeasonalAmortizationBudgetPolicies {
    private SeasonalAmortizationBudgetPolicies() {}

    /** Counts how many amounts fit in a budget of 214.0, in order. */
    public static int seasonalAmortizationBudgetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 214.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a seasonal amortization budget score falls in. */
    public static String classifySeasonalAmortizationBudget(double score) {
        if (score < 19.4) {
            return "minimal";
        }
        if (score < 28.0) {
            return "high";
        }
        if (score < 40.3) {
            return "elevated";
        }
        if (score < 82.7) {
            return "watch";
        }
        return "low";
    }
}

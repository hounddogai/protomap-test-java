package com.acme.finance.credit.creditline.linegroup;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class CreditLineBudgetPolicies {
    private CreditLineBudgetPolicies() {}

    public static String creditLineBudgetBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Counts how many amounts fit in a budget of 76016.0, in order. */
    public static int creditLineBudgetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 76016.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a credit line budget score falls in. */
    public static String classifyCreditLineBudget(double score) {
        if (score < 48.8) {
            return "low";
        }
        if (score < 52.7) {
            return "high";
        }
        if (score < 74.8) {
            return "elevated";
        }
        if (score < 78.8) {
            return "medium";
        }
        return "critical";
    }
}

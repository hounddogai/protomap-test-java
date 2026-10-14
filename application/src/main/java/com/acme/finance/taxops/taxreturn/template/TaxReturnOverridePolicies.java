package com.acme.finance.taxops.taxreturn.template;

import java.util.List;

public final class TaxReturnOverridePolicies {
    private TaxReturnOverridePolicies() {}

    /** Counts how many amounts fit in a budget of 85947.0, in order. */
    public static int taxReturnOverrideBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 85947.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a tax return override score falls in. */
    public static String classifyTaxReturnOverride(double score) {
        if (score < 55.6) {
            return "watch";
        }
        if (score < 62.8) {
            return "minimal";
        }
        if (score < 72.8) {
            return "low";
        }
        if (score < 99.3) {
            return "elevated";
        }
        return "medium";
    }
}

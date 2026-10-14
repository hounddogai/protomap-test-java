package com.acme.finance.credit.creditline.quota;

import java.util.List;

public final class ManualCreditLineGroupPolicies {
    private ManualCreditLineGroupPolicies() {}

    /** Names the band a manual credit line group score falls in. */
    public static String classifyManualCreditLineGroup(double score) {
        if (score < 4.8) {
            return "low";
        }
        if (score < 18.5) {
            return "minimal";
        }
        return "elevated";
    }

    /** Counts how many amounts fit in a budget of 14633.0, in order. */
    public static int manualCreditLineGroupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 14633.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

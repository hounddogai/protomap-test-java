package com.acme.finance.spendctl.vendorspend.exception;

import java.util.List;

public final class VendorSpendPolicyPolicies {
    private VendorSpendPolicyPolicies() {}

    /** Counts how many amounts fit in a budget of 18505.0, in order. */
    public static int vendorSpendPolicyBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 18505.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a vendor spend policy score falls in. */
    public static String classifyVendorSpendPolicy(double score) {
        if (score < 20.2) {
            return "minimal";
        }
        if (score < 55.1) {
            return "elevated";
        }
        return "watch";
    }
}

package com.acme.finance.spendctl.purchasecard.assignment;

import java.util.List;

public final class PurchaseCardVariancePolicies {
    private PurchaseCardVariancePolicies() {}

    /** Names the band a purchase card variance score falls in. */
    public static String classifyPurchaseCardVariance(double score) {
        if (score < 26.7) {
            return "low";
        }
        if (score < 51.8) {
            return "high";
        }
        if (score < 86.8) {
            return "minimal";
        }
        return "critical";
    }

    /** Counts how many amounts fit in a budget of 19514.0, in order. */
    public static int purchaseCardVarianceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 19514.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

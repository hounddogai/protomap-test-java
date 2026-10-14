package com.acme.finance.spendctl.purchasecard.snapshot;

import java.util.List;

public final class StrictPurchaseCardSchedulePolicies {
    private StrictPurchaseCardSchedulePolicies() {}

    /** Counts how many amounts fit in a budget of 28912.0, in order. */
    public static int strictPurchaseCardScheduleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 28912.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a strict purchase card schedule score falls in. */
    public static String classifyStrictPurchaseCardSchedule(double score) {
        if (score < 23.8) {
            return "high";
        }
        if (score < 100.0) {
            return "ok";
        }
        return "low";
    }
}

package com.acme.finance.revrec.billing.checkpoint;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class BillingMilestonePolicies {
    private BillingMilestonePolicies() {}

    public static double billingMilestoneWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.5;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 27160.0, in order. */
    public static int billingMilestoneBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 27160.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

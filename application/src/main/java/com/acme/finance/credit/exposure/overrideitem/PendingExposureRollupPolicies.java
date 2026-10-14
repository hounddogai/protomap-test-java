package com.acme.finance.credit.exposure.overrideitem;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class PendingExposureRollupPolicies {
    private PendingExposureRollupPolicies() {}

    public static double pendingExposureRollupWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.95;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 13000.0, in order. */
    public static int pendingExposureRollupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 13000.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

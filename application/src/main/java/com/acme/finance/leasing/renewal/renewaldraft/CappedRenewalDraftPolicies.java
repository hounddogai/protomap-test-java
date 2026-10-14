package com.acme.finance.leasing.renewal.renewaldraft;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class CappedRenewalDraftPolicies {
    private CappedRenewalDraftPolicies() {}

    /** Counts how many amounts fit in a budget of 83708.0, in order. */
    public static int cappedRenewalDraftBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 83708.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double cappedRenewalDraftWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.25;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}

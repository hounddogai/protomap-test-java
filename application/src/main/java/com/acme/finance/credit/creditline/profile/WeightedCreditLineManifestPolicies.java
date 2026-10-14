package com.acme.finance.credit.creditline.profile;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class WeightedCreditLineManifestPolicies {
    private WeightedCreditLineManifestPolicies() {}

    /** Counts how many amounts fit in a budget of 71620.0, in order. */
    public static int weightedCreditLineManifestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 71620.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double weightedCreditLineManifestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.36;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}

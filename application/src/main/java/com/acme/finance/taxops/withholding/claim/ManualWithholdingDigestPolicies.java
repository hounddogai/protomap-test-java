package com.acme.finance.taxops.withholding.claim;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class ManualWithholdingDigestPolicies {
    private ManualWithholdingDigestPolicies() {}

    public static double manualWithholdingDigestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.74;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 20491.0, in order. */
    public static int manualWithholdingDigestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 20491.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

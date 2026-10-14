package com.acme.finance.credit.creditline.proposal;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class CreditLineSegmentPolicies {
    private CreditLineSegmentPolicies() {}

    /** Counts how many amounts fit in a budget of 520.0, in order. */
    public static int creditLineSegmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 520.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double creditLineSegmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.84;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}

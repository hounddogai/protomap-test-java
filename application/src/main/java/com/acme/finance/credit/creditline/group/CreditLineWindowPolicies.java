package com.acme.finance.credit.creditline.group;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class CreditLineWindowPolicies {
    private CreditLineWindowPolicies() {}

    /** Counts how many amounts fit in a budget of 70574.0, in order. */
    public static int creditLineWindowBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 70574.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double creditLineWindowWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.16;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}

package com.acme.finance.investor.allocation.metric;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class RegionalAllocationItemPolicies {
    private RegionalAllocationItemPolicies() {}

    public static double regionalAllocationItemWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.73;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 8669.0, in order. */
    public static int regionalAllocationItemBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 8669.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

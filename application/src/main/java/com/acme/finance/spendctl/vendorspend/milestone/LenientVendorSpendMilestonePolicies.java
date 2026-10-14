package com.acme.finance.spendctl.vendorspend.milestone;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class LenientVendorSpendMilestonePolicies {
    private LenientVendorSpendMilestonePolicies() {}

    public static double lenientVendorSpendMilestoneWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.73;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 61407.0, in order. */
    public static int lenientVendorSpendMilestoneBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 61407.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

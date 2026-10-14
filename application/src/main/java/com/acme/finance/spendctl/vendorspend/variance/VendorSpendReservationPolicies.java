package com.acme.finance.spendctl.vendorspend.variance;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class VendorSpendReservationPolicies {
    private VendorSpendReservationPolicies() {}

    /** Counts how many amounts fit in a budget of 68051.0, in order. */
    public static int vendorSpendReservationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 68051.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double vendorSpendReservationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.89;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int vendorSpendReservationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }
}

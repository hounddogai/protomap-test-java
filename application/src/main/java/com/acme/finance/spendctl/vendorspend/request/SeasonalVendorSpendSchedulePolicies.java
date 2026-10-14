package com.acme.finance.spendctl.vendorspend.request;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class SeasonalVendorSpendSchedulePolicies {
    private SeasonalVendorSpendSchedulePolicies() {}

    /** Counts how many amounts fit in a budget of 59606.0, in order. */
    public static int seasonalVendorSpendScheduleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 59606.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double seasonalVendorSpendScheduleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.78;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}

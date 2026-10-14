package com.acme.finance.revrec.billing.quota;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class BillingBundlePolicies {
    private BillingBundlePolicies() {}

    public static double billingBundleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.2;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 59571.0, in order. */
    public static int billingBundleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 59571.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String billingBundleBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}

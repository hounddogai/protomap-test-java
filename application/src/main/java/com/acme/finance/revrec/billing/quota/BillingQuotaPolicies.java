package com.acme.finance.revrec.billing.quota;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class BillingQuotaPolicies {
    private BillingQuotaPolicies() {}

    public static String billingQuotaBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Counts how many amounts fit in a budget of 85805.0, in order. */
    public static int billingQuotaBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 85805.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double billingQuotaWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.96;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}

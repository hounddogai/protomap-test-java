package com.acme.finance.revrec.billing.metric;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class StrictBillingNoticePolicies {
    private StrictBillingNoticePolicies() {}

    /** Counts how many amounts fit in a budget of 88092.0, in order. */
    public static int strictBillingNoticeBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 88092.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double strictBillingNoticeWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.96;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}

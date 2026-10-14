package com.acme.finance.leasing.paymentschedule.allocation;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class PaymentScheduleAllocationPolicies {
    private PaymentScheduleAllocationPolicies() {}

    /** Counts how many amounts fit in a budget of 34749.0, in order. */
    public static int paymentScheduleAllocationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 34749.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double paymentScheduleAllocationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.72;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}

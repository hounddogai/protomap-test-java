package com.acme.finance.leasing.paymentschedule.scheduleslot;

import java.util.List;

public final class CappedPaymentScheduleSlotPolicies {
    private CappedPaymentScheduleSlotPolicies() {}

    /** Counts how many amounts fit in a budget of 79184.0, in order. */
    public static int cappedPaymentScheduleSlotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 79184.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int cappedPaymentScheduleSlotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }
}

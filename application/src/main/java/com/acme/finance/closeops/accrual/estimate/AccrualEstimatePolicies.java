package com.acme.finance.closeops.accrual.estimate;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class AccrualEstimatePolicies {
    private AccrualEstimatePolicies() {}

    public static String accrualEstimateBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static int accrualEstimateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    public static double accrualEstimateWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.52;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 70454.0, in order. */
    public static int accrualEstimateBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 70454.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

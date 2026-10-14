package com.acme.finance.fpna.allocation.overrideitem;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class AllocationOverridePolicies {
    private AllocationOverridePolicies() {}

    public static double allocationOverrideWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.46;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String allocationOverrideBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Counts how many amounts fit in a budget of 33855.0, in order. */
    public static int allocationOverrideBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 33855.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int allocationOverrideSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }
}

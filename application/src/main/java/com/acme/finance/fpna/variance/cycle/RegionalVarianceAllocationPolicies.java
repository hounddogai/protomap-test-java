package com.acme.finance.fpna.variance.cycle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class RegionalVarianceAllocationPolicies {
    private RegionalVarianceAllocationPolicies() {}

    public static double regionalVarianceAllocationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.64;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int regionalVarianceAllocationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    /** Counts how many amounts fit in a budget of 10996.0, in order. */
    public static int regionalVarianceAllocationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 10996.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

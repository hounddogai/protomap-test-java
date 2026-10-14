package com.acme.finance.investor.allocation.entry;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class AllocationMappingPolicies {
    private AllocationMappingPolicies() {}

    /** Counts how many amounts fit in a budget of 50378.0, in order. */
    public static int allocationMappingBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 50378.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double allocationMappingWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.71;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int allocationMappingSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }
}

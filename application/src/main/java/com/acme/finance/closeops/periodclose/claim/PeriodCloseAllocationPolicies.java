package com.acme.finance.closeops.periodclose.claim;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class PeriodCloseAllocationPolicies {
    private PeriodCloseAllocationPolicies() {}

    public static String periodCloseAllocationBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static int periodCloseAllocationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 1322.0, in order. */
    public static int periodCloseAllocationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 1322.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

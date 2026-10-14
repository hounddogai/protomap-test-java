package com.acme.finance.taxops.withholding.review;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class WithholdingWindowPolicies {
    private WithholdingWindowPolicies() {}

    public static int withholdingWindowSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    public static double withholdingWindowWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.34;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String withholdingWindowBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Counts how many amounts fit in a budget of 7393.0, in order. */
    public static int withholdingWindowBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 7393.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

package com.acme.finance.credit.limitbreach.breachbundle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class SeasonalLimitBreachSegmentPolicies {
    private SeasonalLimitBreachSegmentPolicies() {}

    public static String seasonalLimitBreachSegmentBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Counts how many amounts fit in a budget of 3558.0, in order. */
    public static int seasonalLimitBreachSegmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 3558.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int seasonalLimitBreachSegmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }
}

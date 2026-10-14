package com.acme.finance.fpna.variance.draft;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class VarianceNoticePolicies {
    private VarianceNoticePolicies() {}

    public static String varianceNoticeBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static int varianceNoticeSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    /** Counts how many amounts fit in a budget of 79792.0, in order. */
    public static int varianceNoticeBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 79792.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

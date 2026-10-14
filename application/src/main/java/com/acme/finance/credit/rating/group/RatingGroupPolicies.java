package com.acme.finance.credit.rating.group;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class RatingGroupPolicies {
    private RatingGroupPolicies() {}

    public static int ratingGroupSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    public static String ratingGroupBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Counts how many amounts fit in a budget of 73192.0, in order. */
    public static int ratingGroupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 73192.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

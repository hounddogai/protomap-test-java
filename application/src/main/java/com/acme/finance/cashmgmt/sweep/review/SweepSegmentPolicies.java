package com.acme.finance.cashmgmt.sweep.review;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class SweepSegmentPolicies {
    private SweepSegmentPolicies() {}

    public static String sweepSegmentBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Counts how many amounts fit in a budget of 11329.0, in order. */
    public static int sweepSegmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 11329.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

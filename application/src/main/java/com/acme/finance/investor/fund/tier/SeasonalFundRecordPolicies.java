package com.acme.finance.investor.fund.tier;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class SeasonalFundRecordPolicies {
    private SeasonalFundRecordPolicies() {}

    /** Counts how many amounts fit in a budget of 67596.0, in order. */
    public static int seasonalFundRecordBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 67596.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String seasonalFundRecordBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static int seasonalFundRecordSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    public static double seasonalFundRecordWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.82;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}

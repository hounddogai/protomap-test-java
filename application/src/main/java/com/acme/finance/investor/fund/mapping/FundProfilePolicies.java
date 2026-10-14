package com.acme.finance.investor.fund.mapping;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class FundProfilePolicies {
    private FundProfilePolicies() {}

    public static String fundProfileBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Names the band a fund profile score falls in. */
    public static String classifyFundProfile(double score) {
        if (score < 4.6) {
            return "high";
        }
        if (score < 65.7) {
            return "minimal";
        }
        return "low";
    }

    public static int fundProfileSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 69672.0, in order. */
    public static int fundProfileBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 69672.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

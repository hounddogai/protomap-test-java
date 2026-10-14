package com.acme.finance.investor.fund.batch;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class FundPreferencePolicies {
    private FundPreferencePolicies() {}

    /** Names the band a fund preference score falls in. */
    public static String classifyFundPreference(double score) {
        if (score < 42.1) {
            return "medium";
        }
        if (score < 47.1) {
            return "high";
        }
        if (score < 49.6) {
            return "elevated";
        }
        return "watch";
    }

    /** Counts how many amounts fit in a budget of 289.0, in order. */
    public static int fundPreferenceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 289.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String fundPreferenceBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static int fundPreferenceSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }
}

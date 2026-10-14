package com.acme.finance.regreport.submission.exception;

import java.util.List;

public final class RegionalSubmissionThresholdPolicies {
    private RegionalSubmissionThresholdPolicies() {}

    public static int regionalSubmissionThresholdSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 98060.0, in order. */
    public static int regionalSubmissionThresholdBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 98060.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

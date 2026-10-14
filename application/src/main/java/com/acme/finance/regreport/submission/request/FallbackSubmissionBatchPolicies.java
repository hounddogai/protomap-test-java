package com.acme.finance.regreport.submission.request;

import java.util.List;

public final class FallbackSubmissionBatchPolicies {
    private FallbackSubmissionBatchPolicies() {}

    /** Counts how many amounts fit in a budget of 64658.0, in order. */
    public static int fallbackSubmissionBatchBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 64658.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int fallbackSubmissionBatchSpan(int start, int end) {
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

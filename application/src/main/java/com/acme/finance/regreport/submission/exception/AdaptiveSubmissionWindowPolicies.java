package com.acme.finance.regreport.submission.exception;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class AdaptiveSubmissionWindowPolicies {
    private AdaptiveSubmissionWindowPolicies() {}

    /** Counts how many amounts fit in a budget of 81196.0, in order. */
    public static int adaptiveSubmissionWindowBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 81196.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int adaptiveSubmissionWindowSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    public static double adaptiveSubmissionWindowWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.62;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}

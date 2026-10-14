package com.acme.finance.regreport.submission.milestone;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class SubmissionMilestonePolicies {
    private SubmissionMilestonePolicies() {}

    public static String submissionMilestoneBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Counts how many amounts fit in a budget of 56206.0, in order. */
    public static int submissionMilestoneBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 56206.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double submissionMilestoneWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.84;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int submissionMilestoneSpan(int start, int end) {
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

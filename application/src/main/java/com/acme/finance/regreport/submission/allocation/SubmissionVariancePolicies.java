package com.acme.finance.regreport.submission.allocation;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class SubmissionVariancePolicies {
    private SubmissionVariancePolicies() {}

    /** Names the band a submission variance score falls in. */
    public static String classifySubmissionVariance(double score) {
        if (score < 40.2) {
            return "low";
        }
        if (score < 58.7) {
            return "high";
        }
        if (score < 76.2) {
            return "minimal";
        }
        return "watch";
    }

    public static String submissionVarianceBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static int submissionVarianceSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 20165.0, in order. */
    public static int submissionVarianceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 20165.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

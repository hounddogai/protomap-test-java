package com.acme.finance.regreport.submission.metric;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class SubmissionMetricPolicies {
    private SubmissionMetricPolicies() {}

    public static int submissionMetricSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    /** Counts how many amounts fit in a budget of 657.0, in order. */
    public static int submissionMetricBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 657.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a submission metric score falls in. */
    public static String classifySubmissionMetric(double score) {
        if (score < 7.2) {
            return "elevated";
        }
        if (score < 16.9) {
            return "medium";
        }
        if (score < 75.8) {
            return "ok";
        }
        if (score < 78.1) {
            return "low";
        }
        return "high";
    }

    public static String submissionMetricBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}

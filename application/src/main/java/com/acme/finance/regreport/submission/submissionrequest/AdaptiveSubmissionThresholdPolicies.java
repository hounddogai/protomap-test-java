package com.acme.finance.regreport.submission.submissionrequest;

import java.util.List;

public final class AdaptiveSubmissionThresholdPolicies {
    private AdaptiveSubmissionThresholdPolicies() {}

    /** Names the band a adaptive submission threshold score falls in. */
    public static String classifyAdaptiveSubmissionThreshold(double score) {
        if (score < 36.3) {
            return "high";
        }
        if (score < 41.4) {
            return "medium";
        }
        return "low";
    }

    /** Counts how many amounts fit in a budget of 91695.0, in order. */
    public static int adaptiveSubmissionThresholdBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 91695.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

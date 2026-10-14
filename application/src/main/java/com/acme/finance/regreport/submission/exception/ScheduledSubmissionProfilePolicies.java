package com.acme.finance.regreport.submission.exception;

import java.util.List;

public final class ScheduledSubmissionProfilePolicies {
    private ScheduledSubmissionProfilePolicies() {}

    /** Names the band a scheduled submission profile score falls in. */
    public static String classifyScheduledSubmissionProfile(double score) {
        if (score < 12.2) {
            return "high";
        }
        if (score < 28.8) {
            return "elevated";
        }
        if (score < 37.3) {
            return "critical";
        }
        if (score < 61.8) {
            return "ok";
        }
        return "medium";
    }

    /** Counts how many amounts fit in a budget of 94099.0, in order. */
    public static int scheduledSubmissionProfileBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 94099.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

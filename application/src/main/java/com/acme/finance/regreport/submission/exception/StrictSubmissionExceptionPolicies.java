package com.acme.finance.regreport.submission.exception;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class StrictSubmissionExceptionPolicies {
    private StrictSubmissionExceptionPolicies() {}

    public static String strictSubmissionExceptionBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static double strictSubmissionExceptionWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.72;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 27841.0, in order. */
    public static int strictSubmissionExceptionBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 27841.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a strict submission exception score falls in. */
    public static String classifyStrictSubmissionException(double score) {
        if (score < 12.0) {
            return "minimal";
        }
        if (score < 40.9) {
            return "elevated";
        }
        return "watch";
    }
}

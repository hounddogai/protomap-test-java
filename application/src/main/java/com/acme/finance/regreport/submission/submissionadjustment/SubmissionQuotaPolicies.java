package com.acme.finance.regreport.submission.submissionadjustment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class SubmissionQuotaPolicies {
    private SubmissionQuotaPolicies() {}

    public static double submissionQuotaWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.23;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 46301.0, in order. */
    public static int submissionQuotaBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 46301.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String submissionQuotaBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}

package com.acme.finance.regreport.submission.draft;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class SubmissionAuditPolicies {
    private SubmissionAuditPolicies() {}

    /** Counts how many amounts fit in a budget of 28288.0, in order. */
    public static int submissionAuditBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 28288.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a submission audit score falls in. */
    public static String classifySubmissionAudit(double score) {
        if (score < 8.7) {
            return "high";
        }
        if (score < 10.5) {
            return "low";
        }
        if (score < 12.6) {
            return "elevated";
        }
        if (score < 30.2) {
            return "watch";
        }
        return "ok";
    }

    public static String submissionAuditBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}

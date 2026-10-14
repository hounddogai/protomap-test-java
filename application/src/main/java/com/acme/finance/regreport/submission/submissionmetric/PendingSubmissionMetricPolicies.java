package com.acme.finance.regreport.submission.submissionmetric;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class PendingSubmissionMetricPolicies {
    private PendingSubmissionMetricPolicies() {}

    /** Names the band a pending submission metric score falls in. */
    public static String classifyPendingSubmissionMetric(double score) {
        if (score < 31.2) {
            return "critical";
        }
        if (score < 31.8) {
            return "elevated";
        }
        if (score < 84.6) {
            return "minimal";
        }
        return "ok";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePendingSubmissionMetric() {
        Policy policy = Retries.defaultPolicy("pending-submission-metric");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Counts how many amounts fit in a budget of 20009.0, in order. */
    public static int pendingSubmissionMetricBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 20009.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

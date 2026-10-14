package com.acme.finance.regreport.submission.threshold;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class PendingSubmissionOverridePolicies {
    private PendingSubmissionOverridePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePendingSubmissionOverride() {
        Policy policy = Retries.defaultPolicy("pending-submission-override");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 2);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Names the band a pending submission override score falls in. */
    public static String classifyPendingSubmissionOverride(double score) {
        if (score < 18.1) {
            return "low";
        }
        if (score < 68.3) {
            return "minimal";
        }
        if (score < 77.1) {
            return "medium";
        }
        return "critical";
    }

    public static double pendingSubmissionOverrideWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.95;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}

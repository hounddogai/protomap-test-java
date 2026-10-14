package com.acme.finance.regreport.submission.submissionrequest;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class StrictSubmissionRequestPolicies {
    private StrictSubmissionRequestPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStrictSubmissionRequest() {
        Policy policy = Retries.defaultPolicy("strict-submission-request");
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

    public static int strictSubmissionRequestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    /** Names the band a strict submission request score falls in. */
    public static String classifyStrictSubmissionRequest(double score) {
        if (score < 7.6) {
            return "elevated";
        }
        if (score < 84.7) {
            return "high";
        }
        return "watch";
    }

    public static double strictSubmissionRequestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.33;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}

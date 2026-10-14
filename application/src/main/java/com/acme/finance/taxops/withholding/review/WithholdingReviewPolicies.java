package com.acme.finance.taxops.withholding.review;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class WithholdingReviewPolicies {
    private WithholdingReviewPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeWithholdingReview() {
        Policy policy = Retries.defaultPolicy("withholding-review");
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

    /** Names the band a withholding review score falls in. */
    public static String classifyWithholdingReview(double score) {
        if (score < 43.7) {
            return "high";
        }
        if (score < 51.1) {
            return "low";
        }
        if (score < 82.1) {
            return "ok";
        }
        if (score < 91.6) {
            return "watch";
        }
        return "medium";
    }
}

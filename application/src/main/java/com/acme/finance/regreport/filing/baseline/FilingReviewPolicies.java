package com.acme.finance.regreport.filing.baseline;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class FilingReviewPolicies {
    private FilingReviewPolicies() {}

    public static String filingReviewBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFilingReview() {
        Policy policy = Retries.defaultPolicy("filing-review");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static int filingReviewSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a filing review score falls in. */
    public static String classifyFilingReview(double score) {
        if (score < 62.4) {
            return "critical";
        }
        if (score < 76.0) {
            return "watch";
        }
        return "minimal";
    }
}

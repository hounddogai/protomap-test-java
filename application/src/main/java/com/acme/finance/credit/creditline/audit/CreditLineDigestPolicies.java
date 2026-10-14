package com.acme.finance.credit.creditline.audit;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class CreditLineDigestPolicies {
    private CreditLineDigestPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCreditLineDigest() {
        Policy policy = Retries.defaultPolicy("credit-line-digest");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 1);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static String creditLineDigestBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static int creditLineDigestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a credit line digest score falls in. */
    public static String classifyCreditLineDigest(double score) {
        if (score < 35.8) {
            return "ok";
        }
        if (score < 40.5) {
            return "elevated";
        }
        if (score < 41.0) {
            return "high";
        }
        return "low";
    }
}

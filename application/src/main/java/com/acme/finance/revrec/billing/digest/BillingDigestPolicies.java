package com.acme.finance.revrec.billing.digest;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class BillingDigestPolicies {
    private BillingDigestPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBillingDigest() {
        Policy policy = Retries.defaultPolicy("billing-digest");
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

    /** Names the band a billing digest score falls in. */
    public static String classifyBillingDigest(double score) {
        if (score < 35.9) {
            return "minimal";
        }
        if (score < 59.5) {
            return "ok";
        }
        if (score < 88.8) {
            return "watch";
        }
        return "critical";
    }
}

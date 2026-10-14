package com.acme.finance.taxops.provision.provisionexception;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class PrimaryProvisionSegmentPolicies {
    private PrimaryProvisionSegmentPolicies() {}

    public static String primaryProvisionSegmentBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePrimaryProvisionSegment() {
        Policy policy = Retries.defaultPolicy("primary-provision-segment");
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

    /** Names the band a primary provision segment score falls in. */
    public static String classifyPrimaryProvisionSegment(double score) {
        if (score < 10.4) {
            return "high";
        }
        if (score < 18.8) {
            return "critical";
        }
        if (score < 76.7) {
            return "ok";
        }
        if (score < 89.0) {
            return "elevated";
        }
        return "watch";
    }
}

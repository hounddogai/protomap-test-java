package com.acme.finance.fpna.variance.variancebundle;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class StrictVarianceThresholdPolicies {
    private StrictVarianceThresholdPolicies() {}

    /** Names the band a strict variance threshold score falls in. */
    public static String classifyStrictVarianceThreshold(double score) {
        if (score < 9.1) {
            return "medium";
        }
        if (score < 44.2) {
            return "elevated";
        }
        if (score < 62.5) {
            return "minimal";
        }
        return "high";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStrictVarianceThreshold() {
        Policy policy = Retries.defaultPolicy("strict-variance-threshold");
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

    public static String strictVarianceThresholdBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}

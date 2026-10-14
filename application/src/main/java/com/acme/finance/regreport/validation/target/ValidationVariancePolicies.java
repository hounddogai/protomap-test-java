package com.acme.finance.regreport.validation.target;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class ValidationVariancePolicies {
    private ValidationVariancePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeValidationVariance() {
        Policy policy = Retries.defaultPolicy("validation-variance");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 4);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static String validationVarianceBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Names the band a validation variance score falls in. */
    public static String classifyValidationVariance(double score) {
        if (score < 67.8) {
            return "low";
        }
        if (score < 98.6) {
            return "minimal";
        }
        return "high";
    }
}

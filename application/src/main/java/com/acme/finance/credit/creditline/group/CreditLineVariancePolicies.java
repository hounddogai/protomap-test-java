package com.acme.finance.credit.creditline.group;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class CreditLineVariancePolicies {
    private CreditLineVariancePolicies() {}

    public static double creditLineVarianceWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.69;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a credit line variance score falls in. */
    public static String classifyCreditLineVariance(double score) {
        if (score < 50.0) {
            return "elevated";
        }
        if (score < 56.4) {
            return "minimal";
        }
        if (score < 62.5) {
            return "watch";
        }
        if (score < 77.9) {
            return "low";
        }
        return "medium";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCreditLineVariance() {
        Policy policy = Retries.defaultPolicy("credit-line-variance");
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
}

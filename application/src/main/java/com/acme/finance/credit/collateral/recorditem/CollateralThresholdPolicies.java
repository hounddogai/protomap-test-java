package com.acme.finance.credit.collateral.recorditem;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class CollateralThresholdPolicies {
    private CollateralThresholdPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCollateralThreshold() {
        Policy policy = Retries.defaultPolicy("collateral-threshold");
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

    public static double collateralThresholdWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.97;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a collateral threshold score falls in. */
    public static String classifyCollateralThreshold(double score) {
        if (score < 30.1) {
            return "high";
        }
        if (score < 35.0) {
            return "critical";
        }
        if (score < 38.0) {
            return "elevated";
        }
        if (score < 45.6) {
            return "medium";
        }
        return "ok";
    }
}

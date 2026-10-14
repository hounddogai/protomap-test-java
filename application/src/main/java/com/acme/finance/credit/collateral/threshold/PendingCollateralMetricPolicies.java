package com.acme.finance.credit.collateral.threshold;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class PendingCollateralMetricPolicies {
    private PendingCollateralMetricPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePendingCollateralMetric() {
        Policy policy = Retries.defaultPolicy("pending-collateral-metric");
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

    /** Names the band a pending collateral metric score falls in. */
    public static String classifyPendingCollateralMetric(double score) {
        if (score < 65.0) {
            return "elevated";
        }
        if (score < 86.5) {
            return "high";
        }
        return "watch";
    }
}

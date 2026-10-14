package com.acme.finance.credit.collateral.recorditem;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class LenientCollateralTargetPolicies {
    private LenientCollateralTargetPolicies() {}

    public static double lenientCollateralTargetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.09;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLenientCollateralTarget() {
        Policy policy = Retries.defaultPolicy("lenient-collateral-target");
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

    /** Names the band a lenient collateral target score falls in. */
    public static String classifyLenientCollateralTarget(double score) {
        if (score < 68.7) {
            return "medium";
        }
        if (score < 75.5) {
            return "low";
        }
        return "elevated";
    }
}

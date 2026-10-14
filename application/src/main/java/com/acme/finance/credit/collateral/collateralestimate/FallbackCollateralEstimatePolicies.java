package com.acme.finance.credit.collateral.collateralestimate;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class FallbackCollateralEstimatePolicies {
    private FallbackCollateralEstimatePolicies() {}

    public static String fallbackCollateralEstimateBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static int fallbackCollateralEstimateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackCollateralEstimate() {
        Policy policy = Retries.defaultPolicy("fallback-collateral-estimate");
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
}

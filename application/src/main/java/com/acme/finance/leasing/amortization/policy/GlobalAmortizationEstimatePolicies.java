package com.acme.finance.leasing.amortization.policy;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class GlobalAmortizationEstimatePolicies {
    private GlobalAmortizationEstimatePolicies() {}

    /** Names the band a global amortization estimate score falls in. */
    public static String classifyGlobalAmortizationEstimate(double score) {
        if (score < 16.4) {
            return "ok";
        }
        if (score < 28.7) {
            return "critical";
        }
        if (score < 37.7) {
            return "watch";
        }
        return "elevated";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalAmortizationEstimate() {
        Policy policy = Retries.defaultPolicy("global-amortization-estimate");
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

    public static int globalAmortizationEstimateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }
}

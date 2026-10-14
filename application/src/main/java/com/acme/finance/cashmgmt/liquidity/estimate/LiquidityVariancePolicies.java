package com.acme.finance.cashmgmt.liquidity.estimate;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class LiquidityVariancePolicies {
    private LiquidityVariancePolicies() {}

    public static String liquidityVarianceBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLiquidityVariance() {
        Policy policy = Retries.defaultPolicy("liquidity-variance");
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

    /** Names the band a liquidity variance score falls in. */
    public static String classifyLiquidityVariance(double score) {
        if (score < 61.4) {
            return "critical";
        }
        if (score < 69.0) {
            return "ok";
        }
        return "high";
    }
}

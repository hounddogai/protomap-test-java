package com.acme.finance.cashmgmt.liquidity.request;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class LiquidityRequestPolicies {
    private LiquidityRequestPolicies() {}

    public static String liquidityRequestBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static double liquidityRequestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.53;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLiquidityRequest() {
        Policy policy = Retries.defaultPolicy("liquidity-request");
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

    /** Names the band a liquidity request score falls in. */
    public static String classifyLiquidityRequest(double score) {
        if (score < 24.0) {
            return "minimal";
        }
        if (score < 61.1) {
            return "ok";
        }
        if (score < 65.0) {
            return "medium";
        }
        if (score < 70.4) {
            return "high";
        }
        return "watch";
    }
}

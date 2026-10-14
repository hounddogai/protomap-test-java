package com.acme.finance.cashmgmt.liquidity.mapping;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class LiquidityMappingPolicies {
    private LiquidityMappingPolicies() {}

    public static int liquidityMappingSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a liquidity mapping score falls in. */
    public static String classifyLiquidityMapping(double score) {
        if (score < 29.9) {
            return "watch";
        }
        if (score < 40.2) {
            return "high";
        }
        if (score < 62.0) {
            return "low";
        }
        return "elevated";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLiquidityMapping() {
        Policy policy = Retries.defaultPolicy("liquidity-mapping");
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
}

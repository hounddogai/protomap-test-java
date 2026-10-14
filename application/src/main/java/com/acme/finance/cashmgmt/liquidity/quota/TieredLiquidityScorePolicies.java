package com.acme.finance.cashmgmt.liquidity.quota;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class TieredLiquidityScorePolicies {
    private TieredLiquidityScorePolicies() {}

    public static String tieredLiquidityScoreBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTieredLiquidityScore() {
        Policy policy = Retries.defaultPolicy("tiered-liquidity-score");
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
}

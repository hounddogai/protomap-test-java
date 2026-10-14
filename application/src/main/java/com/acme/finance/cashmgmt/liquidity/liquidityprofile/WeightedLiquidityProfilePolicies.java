package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class WeightedLiquidityProfilePolicies {
    private WeightedLiquidityProfilePolicies() {}

    /** Counts how many amounts fit in a budget of 50341.0, in order. */
    public static int weightedLiquidityProfileBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 50341.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a weighted liquidity profile score falls in. */
    public static String classifyWeightedLiquidityProfile(double score) {
        if (score < 4.5) {
            return "watch";
        }
        if (score < 87.7) {
            return "low";
        }
        if (score < 89.6) {
            return "critical";
        }
        return "high";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeWeightedLiquidityProfile() {
        Policy policy = Retries.defaultPolicy("weighted-liquidity-profile");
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
}

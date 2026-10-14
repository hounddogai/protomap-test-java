package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class LiquidityPolicyPolicies {
    private LiquidityPolicyPolicies() {}

    public static String liquidityPolicyBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Counts how many amounts fit in a budget of 14489.0, in order. */
    public static int liquidityPolicyBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 14489.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a liquidity policy score falls in. */
    public static String classifyLiquidityPolicy(double score) {
        if (score < 45.3) {
            return "watch";
        }
        if (score < 45.4) {
            return "medium";
        }
        if (score < 73.6) {
            return "critical";
        }
        return "ok";
    }

    public static int liquidityPolicySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }
}

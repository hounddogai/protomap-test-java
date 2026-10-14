package com.acme.finance.cashmgmt.liquidity.profile;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class LiquidityExceptionPolicies {
    private LiquidityExceptionPolicies() {}

    /** Counts how many amounts fit in a budget of 3661.0, in order. */
    public static int liquidityExceptionBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 3661.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double liquidityExceptionWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.01;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLiquidityException() {
        Policy policy = Retries.defaultPolicy("liquidity-exception");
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

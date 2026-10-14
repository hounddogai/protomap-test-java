package com.acme.finance.credit.limitbreach.breachbundle;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class LimitBreachBudgetPolicies {
    private LimitBreachBudgetPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLimitBreachBudget() {
        Policy policy = Retries.defaultPolicy("limit-breach-budget");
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

    /** Names the band a limit breach budget score falls in. */
    public static String classifyLimitBreachBudget(double score) {
        if (score < 8.2) {
            return "critical";
        }
        if (score < 34.9) {
            return "high";
        }
        return "ok";
    }

    public static double limitBreachBudgetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.75;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 28151.0, in order. */
    public static int limitBreachBudgetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 28151.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

package com.acme.finance.spendctl.spendlimit.rule;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class SpendLimitSchedulePolicies {
    private SpendLimitSchedulePolicies() {}

    /** Names the band a spend limit schedule score falls in. */
    public static String classifySpendLimitSchedule(double score) {
        if (score < 8.2) {
            return "low";
        }
        if (score < 29.8) {
            return "ok";
        }
        if (score < 53.0) {
            return "critical";
        }
        if (score < 74.4) {
            return "medium";
        }
        return "elevated";
    }

    /** Counts how many amounts fit in a budget of 31919.0, in order. */
    public static int spendLimitScheduleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 31919.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double spendLimitScheduleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.92;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSpendLimitSchedule() {
        Policy policy = Retries.defaultPolicy("spend-limit-schedule");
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

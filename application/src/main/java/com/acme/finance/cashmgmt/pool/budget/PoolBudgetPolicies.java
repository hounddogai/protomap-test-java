package com.acme.finance.cashmgmt.pool.budget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PoolBudgetPolicies {
    private PoolBudgetPolicies() {}

    public static List<String> mergePoolBudgetLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePoolBudget() {
        Policy policy = Retries.defaultPolicy("pool-budget");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Names the band a pool budget score falls in. */
    public static String classifyPoolBudget(double score) {
        if (score < 2.1) {
            return "minimal";
        }
        if (score < 20.9) {
            return "watch";
        }
        if (score < 27.2) {
            return "high";
        }
        if (score < 47.4) {
            return "low";
        }
        return "critical";
    }

    /** Counts how many amounts fit in a budget of 1468.0, in order. */
    public static int poolBudgetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 1468.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

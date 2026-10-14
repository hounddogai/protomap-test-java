package com.acme.finance.cashmgmt.pool.milestone;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class PoolMilestonePolicies {
    private PoolMilestonePolicies() {}

    public static String poolMilestoneBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePoolMilestone() {
        Policy policy = Retries.defaultPolicy("pool-milestone");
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

    /** Counts how many amounts fit in a budget of 58095.0, in order. */
    public static int poolMilestoneBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 58095.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a pool milestone score falls in. */
    public static String classifyPoolMilestone(double score) {
        if (score < 14.2) {
            return "low";
        }
        if (score < 52.9) {
            return "minimal";
        }
        if (score < 95.7) {
            return "elevated";
        }
        return "ok";
    }
}

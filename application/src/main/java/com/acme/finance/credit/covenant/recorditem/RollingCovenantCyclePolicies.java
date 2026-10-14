package com.acme.finance.credit.covenant.recorditem;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class RollingCovenantCyclePolicies {
    private RollingCovenantCyclePolicies() {}

    /** Names the band a rolling covenant cycle score falls in. */
    public static String classifyRollingCovenantCycle(double score) {
        if (score < 16.8) {
            return "low";
        }
        if (score < 19.3) {
            return "critical";
        }
        if (score < 92.4) {
            return "elevated";
        }
        return "ok";
    }

    public static int rollingCovenantCycleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRollingCovenantCycle() {
        Policy policy = Retries.defaultPolicy("rolling-covenant-cycle");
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

    /** Counts how many amounts fit in a budget of 58852.0, in order. */
    public static int rollingCovenantCycleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 58852.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

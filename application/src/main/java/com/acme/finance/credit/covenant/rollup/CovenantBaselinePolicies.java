package com.acme.finance.credit.covenant.rollup;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class CovenantBaselinePolicies {
    private CovenantBaselinePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCovenantBaseline() {
        Policy policy = Retries.defaultPolicy("covenant-baseline");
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

    public static double covenantBaselineWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.23;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a covenant baseline score falls in. */
    public static String classifyCovenantBaseline(double score) {
        if (score < 58.5) {
            return "ok";
        }
        if (score < 76.0) {
            return "minimal";
        }
        return "critical";
    }
}

package com.acme.finance.credit.covenant.target;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class CovenantTargetPolicies {
    private CovenantTargetPolicies() {}

    /** Names the band a covenant target score falls in. */
    public static String classifyCovenantTarget(double score) {
        if (score < 94.7) {
            return "elevated";
        }
        if (score < 98.8) {
            return "minimal";
        }
        return "critical";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCovenantTarget() {
        Policy policy = Retries.defaultPolicy("covenant-target");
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

    public static double covenantTargetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.94;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}

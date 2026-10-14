package com.acme.finance.revrec.performanceobligation.cycle;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class PerformanceObligationCyclePolicies {
    private PerformanceObligationCyclePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePerformanceObligationCycle() {
        Policy policy = Retries.defaultPolicy("performance-obligation-cycle");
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

    public static double performanceObligationCycleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.03;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String performanceObligationCycleBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Names the band a performance obligation cycle score falls in. */
    public static String classifyPerformanceObligationCycle(double score) {
        if (score < 1.8) {
            return "critical";
        }
        if (score < 61.4) {
            return "elevated";
        }
        return "low";
    }
}

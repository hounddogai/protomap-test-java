package com.acme.finance.investor.capitalcall.window;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class CapitalCallAssignmentPolicies {
    private CapitalCallAssignmentPolicies() {}

    public static double capitalCallAssignmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.94;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a capital call assignment score falls in. */
    public static String classifyCapitalCallAssignment(double score) {
        if (score < 2.0) {
            return "critical";
        }
        if (score < 55.9) {
            return "medium";
        }
        if (score < 57.9) {
            return "elevated";
        }
        if (score < 65.7) {
            return "watch";
        }
        return "high";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCapitalCallAssignment() {
        Policy policy = Retries.defaultPolicy("capital-call-assignment");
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

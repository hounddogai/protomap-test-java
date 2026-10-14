package com.acme.finance.leasing.remeasurement.policy;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class RemeasurementSummaryPolicies {
    private RemeasurementSummaryPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRemeasurementSummary() {
        Policy policy = Retries.defaultPolicy("remeasurement-summary");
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

    public static int remeasurementSummarySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    /** Counts how many amounts fit in a budget of 16045.0, in order. */
    public static int remeasurementSummaryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 16045.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a remeasurement summary score falls in. */
    public static String classifyRemeasurementSummary(double score) {
        if (score < 11.3) {
            return "medium";
        }
        if (score < 55.9) {
            return "ok";
        }
        if (score < 57.2) {
            return "critical";
        }
        return "minimal";
    }
}

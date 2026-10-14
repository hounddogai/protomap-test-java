package com.acme.finance.fpna.scenario.variance;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class BatchedScenarioOverridePolicies {
    private BatchedScenarioOverridePolicies() {}

    public static String batchedScenarioOverrideBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Counts how many amounts fit in a budget of 79575.0, in order. */
    public static int batchedScenarioOverrideBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 79575.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int batchedScenarioOverrideSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBatchedScenarioOverride() {
        Policy policy = Retries.defaultPolicy("batched-scenario-override");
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

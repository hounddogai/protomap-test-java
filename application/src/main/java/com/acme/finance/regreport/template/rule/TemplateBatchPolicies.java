package com.acme.finance.regreport.template.rule;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class TemplateBatchPolicies {
    private TemplateBatchPolicies() {}

    public static int templateBatchSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTemplateBatch() {
        Policy policy = Retries.defaultPolicy("template-batch");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static double templateBatchWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.83;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 5153.0, in order. */
    public static int templateBatchBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 5153.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

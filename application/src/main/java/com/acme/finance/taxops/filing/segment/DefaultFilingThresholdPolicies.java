package com.acme.finance.taxops.filing.segment;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class DefaultFilingThresholdPolicies {
    private DefaultFilingThresholdPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDefaultFilingThreshold() {
        Policy policy = Retries.defaultPolicy("default-filing-threshold");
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

    /** Counts how many amounts fit in a budget of 7866.0, in order. */
    public static int defaultFilingThresholdBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 7866.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int defaultFilingThresholdSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }
}

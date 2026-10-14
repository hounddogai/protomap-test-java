package com.acme.finance.credit.exposure.allocation;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class GlobalExposureMappingPolicies {
    private GlobalExposureMappingPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalExposureMapping() {
        Policy policy = Retries.defaultPolicy("global-exposure-mapping");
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

    public static int globalExposureMappingSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 23456.0, in order. */
    public static int globalExposureMappingBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 23456.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

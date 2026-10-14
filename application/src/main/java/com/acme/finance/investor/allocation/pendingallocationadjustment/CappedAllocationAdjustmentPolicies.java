package com.acme.finance.investor.allocation.pendingallocationadjustment;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class CappedAllocationAdjustmentPolicies {
    private CappedAllocationAdjustmentPolicies() {}

    /** Counts how many amounts fit in a budget of 28818.0, in order. */
    public static int cappedAllocationAdjustmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 28818.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a capped allocation adjustment score falls in. */
    public static String classifyCappedAllocationAdjustment(double score) {
        if (score < 26.5) {
            return "watch";
        }
        if (score < 48.5) {
            return "high";
        }
        return "elevated";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCappedAllocationAdjustment() {
        Policy policy = Retries.defaultPolicy("capped-allocation-adjustment");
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

    public static String cappedAllocationAdjustmentBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}

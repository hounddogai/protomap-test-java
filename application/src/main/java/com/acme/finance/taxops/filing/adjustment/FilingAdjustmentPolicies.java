package com.acme.finance.taxops.filing.adjustment;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class FilingAdjustmentPolicies {
    private FilingAdjustmentPolicies() {}

    /** Names the band a filing adjustment score falls in. */
    public static String classifyFilingAdjustment(double score) {
        if (score < 73.9) {
            return "high";
        }
        if (score < 98.2) {
            return "elevated";
        }
        return "ok";
    }

    public static int filingAdjustmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    /** Counts how many amounts fit in a budget of 27819.0, in order. */
    public static int filingAdjustmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 27819.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFilingAdjustment() {
        Policy policy = Retries.defaultPolicy("filing-adjustment");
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
}

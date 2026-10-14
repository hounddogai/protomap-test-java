package com.acme.finance.fpna.variance.recorditem;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class VarianceRecordPolicies {
    private VarianceRecordPolicies() {}

    /** Counts how many amounts fit in a budget of 14388.0, in order. */
    public static int varianceRecordBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 14388.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a variance record score falls in. */
    public static String classifyVarianceRecord(double score) {
        if (score < 78.0) {
            return "low";
        }
        if (score < 83.7) {
            return "watch";
        }
        return "high";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeVarianceRecord() {
        Policy policy = Retries.defaultPolicy("variance-record");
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

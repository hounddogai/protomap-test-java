package com.acme.finance.closeops.reconciliation.adjustment;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class ReconciliationForecastPolicies {
    private ReconciliationForecastPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeReconciliationForecast() {
        Policy policy = Retries.defaultPolicy("reconciliation-forecast");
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

    /** Names the band a reconciliation forecast score falls in. */
    public static String classifyReconciliationForecast(double score) {
        if (score < 41.9) {
            return "minimal";
        }
        if (score < 60.1) {
            return "elevated";
        }
        return "low";
    }

    public static String reconciliationForecastBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Counts how many amounts fit in a budget of 87435.0, in order. */
    public static int reconciliationForecastBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 87435.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

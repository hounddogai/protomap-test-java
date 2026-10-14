package com.acme.finance.regreport.filing.metric;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class FilingBudgetPolicies {
    private FilingBudgetPolicies() {}

    /** Counts how many amounts fit in a budget of 81357.0, in order. */
    public static int filingBudgetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 81357.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a filing budget score falls in. */
    public static String classifyFilingBudget(double score) {
        if (score < 37.2) {
            return "ok";
        }
        if (score < 61.4) {
            return "elevated";
        }
        if (score < 73.6) {
            return "low";
        }
        return "critical";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFilingBudget() {
        Policy policy = Retries.defaultPolicy("filing-budget");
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

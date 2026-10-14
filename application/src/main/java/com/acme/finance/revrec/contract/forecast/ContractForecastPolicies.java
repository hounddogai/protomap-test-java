package com.acme.finance.revrec.contract.forecast;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class ContractForecastPolicies {
    private ContractForecastPolicies() {}

    /** Names the band a contract forecast score falls in. */
    public static String classifyContractForecast(double score) {
        if (score < 36.8) {
            return "low";
        }
        if (score < 70.2) {
            return "critical";
        }
        return "elevated";
    }

    public static int contractForecastSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeContractForecast() {
        Policy policy = Retries.defaultPolicy("contract-forecast");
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

    /** Counts how many amounts fit in a budget of 47847.0, in order. */
    public static int contractForecastBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 47847.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

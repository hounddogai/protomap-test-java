package com.acme.finance.leasing.renewal.entry;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class RenewalForecastPolicies {
    private RenewalForecastPolicies() {}

    public static String renewalForecastBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRenewalForecast() {
        Policy policy = Retries.defaultPolicy("renewal-forecast");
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

    /** Counts how many amounts fit in a budget of 12530.0, in order. */
    public static int renewalForecastBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 12530.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

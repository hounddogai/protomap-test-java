package com.acme.finance.regreport.statutoryreturn.digest;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class StatutoryReturnForecastPolicies {
    private StatutoryReturnForecastPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStatutoryReturnForecast() {
        Policy policy = Retries.defaultPolicy("statutory-return-forecast");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static int statutoryReturnForecastSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    public static double statutoryReturnForecastWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.3;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}

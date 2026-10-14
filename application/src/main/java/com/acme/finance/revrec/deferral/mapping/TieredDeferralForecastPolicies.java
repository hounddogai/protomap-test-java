package com.acme.finance.revrec.deferral.mapping;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class TieredDeferralForecastPolicies {
    private TieredDeferralForecastPolicies() {}

    public static String tieredDeferralForecastBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTieredDeferralForecast() {
        Policy policy = Retries.defaultPolicy("tiered-deferral-forecast");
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

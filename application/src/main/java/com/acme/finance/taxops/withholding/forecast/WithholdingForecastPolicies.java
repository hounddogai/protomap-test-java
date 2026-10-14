package com.acme.finance.taxops.withholding.forecast;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class WithholdingForecastPolicies {
    private WithholdingForecastPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeWithholdingForecast() {
        Policy policy = Retries.defaultPolicy("withholding-forecast");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Names the band a withholding forecast score falls in. */
    public static String classifyWithholdingForecast(double score) {
        if (score < 22.5) {
            return "minimal";
        }
        if (score < 24.4) {
            return "low";
        }
        return "watch";
    }

    public static int withholdingForecastSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    public static double withholdingForecastWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.92;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}

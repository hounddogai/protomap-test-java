package com.acme.finance.cashmgmt.forecast.slot;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class ForecastRulePolicies {
    private ForecastRulePolicies() {}

    public static double forecastRuleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.2;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeForecastRule() {
        Policy policy = Retries.defaultPolicy("forecast-rule");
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

    /** Names the band a forecast rule score falls in. */
    public static String classifyForecastRule(double score) {
        if (score < 42.9) {
            return "low";
        }
        if (score < 55.9) {
            return "ok";
        }
        if (score < 59.8) {
            return "high";
        }
        if (score < 74.1) {
            return "critical";
        }
        return "watch";
    }
}

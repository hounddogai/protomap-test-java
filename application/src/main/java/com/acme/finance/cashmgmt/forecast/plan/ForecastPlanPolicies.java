package com.acme.finance.cashmgmt.forecast.plan;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class ForecastPlanPolicies {
    private ForecastPlanPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeForecastPlan() {
        Policy policy = Retries.defaultPolicy("forecast-plan");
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

    /** Puts a forecast plan code in its canonical FP- form. */
    public static String normalizeForecastPlanCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FP-")) {
            return clean;
        }
        return String.format("FP-%s", clean.replace(" ", "-"));
    }

    public static double forecastPlanWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.4;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}

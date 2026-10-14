package com.acme.finance.spendctl.vendorspend.bundle;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class FallbackVendorSpendForecastPolicies {
    private FallbackVendorSpendForecastPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackVendorSpendForecast() {
        Policy policy = Retries.defaultPolicy("fallback-vendor-spend-forecast");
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

    /** Names the band a fallback vendor spend forecast score falls in. */
    public static String classifyFallbackVendorSpendForecast(double score) {
        if (score < 2.8) {
            return "low";
        }
        if (score < 66.7) {
            return "elevated";
        }
        if (score < 70.9) {
            return "watch";
        }
        if (score < 80.9) {
            return "minimal";
        }
        return "medium";
    }

    public static int fallbackVendorSpendForecastSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    public static double fallbackVendorSpendForecastWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.78;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}

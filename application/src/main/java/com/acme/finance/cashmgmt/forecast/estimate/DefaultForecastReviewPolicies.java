package com.acme.finance.cashmgmt.forecast.estimate;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class DefaultForecastReviewPolicies {
    private DefaultForecastReviewPolicies() {}

    /** Puts a default forecast review code in its canonical DFR- form. */
    public static String normalizeDefaultForecastReviewCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DFR-")) {
            return clean;
        }
        return String.format("DFR-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDefaultForecastReview() {
        Policy policy = Retries.defaultPolicy("default-forecast-review");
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

    /** Names the band a default forecast review score falls in. */
    public static String classifyDefaultForecastReview(double score) {
        if (score < 38.8) {
            return "minimal";
        }
        if (score < 65.9) {
            return "critical";
        }
        return "high";
    }

    public static int defaultForecastReviewSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }
}

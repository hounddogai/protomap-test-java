package com.acme.finance.cashmgmt.forecast.threshold;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class ForecastThresholdPolicies {
    private ForecastThresholdPolicies() {}

    /** Puts a forecast threshold code in its canonical FT- form. */
    public static String normalizeForecastThresholdCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FT-")) {
            return clean;
        }
        return String.format("FT-%s", clean.replace(" ", "-"));
    }

    public static int forecastThresholdSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a forecast threshold score falls in. */
    public static String classifyForecastThreshold(double score) {
        if (score < 11.5) {
            return "ok";
        }
        if (score < 35.7) {
            return "medium";
        }
        return "elevated";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeForecastThreshold() {
        Policy policy = Retries.defaultPolicy("forecast-threshold");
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
}

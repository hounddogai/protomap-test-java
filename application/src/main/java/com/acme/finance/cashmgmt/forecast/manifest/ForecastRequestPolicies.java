package com.acme.finance.cashmgmt.forecast.manifest;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class ForecastRequestPolicies {
    private ForecastRequestPolicies() {}

    /** Puts a forecast request code in its canonical FR- form. */
    public static String normalizeForecastRequestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FR-")) {
            return clean;
        }
        return String.format("FR-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeForecastRequest() {
        Policy policy = Retries.defaultPolicy("forecast-request");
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

    /** Names the band a forecast request score falls in. */
    public static String classifyForecastRequest(double score) {
        if (score < 29.3) {
            return "elevated";
        }
        if (score < 38.8) {
            return "ok";
        }
        if (score < 76.4) {
            return "minimal";
        }
        if (score < 78.9) {
            return "high";
        }
        return "low";
    }
}

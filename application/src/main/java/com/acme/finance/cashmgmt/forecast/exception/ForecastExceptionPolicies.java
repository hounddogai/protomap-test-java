package com.acme.finance.cashmgmt.forecast.exception;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class ForecastExceptionPolicies {
    private ForecastExceptionPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeForecastException() {
        Policy policy = Retries.defaultPolicy("forecast-exception");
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

    /** Puts a forecast exception code in its canonical FE- form. */
    public static String normalizeForecastExceptionCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FE-")) {
            return clean;
        }
        return String.format("FE-%s", clean.replace(" ", "-"));
    }
}

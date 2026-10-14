package com.acme.finance.investor.capitalcall.forecast;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class AdaptiveCapitalCallForecastPolicies {
    private AdaptiveCapitalCallForecastPolicies() {}

    /** Puts a adaptive capital call forecast code in its canonical ACCF- form. */
    public static String normalizeAdaptiveCapitalCallForecastCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ACCF-")) {
            return clean;
        }
        return String.format("ACCF-%s", clean.replace(" ", "-"));
    }

    public static double adaptiveCapitalCallForecastWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.13;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAdaptiveCapitalCallForecast() {
        Policy policy = Retries.defaultPolicy("adaptive-capital-call-forecast");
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
}

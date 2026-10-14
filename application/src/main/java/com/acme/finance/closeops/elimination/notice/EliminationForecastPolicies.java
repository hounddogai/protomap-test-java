package com.acme.finance.closeops.elimination.notice;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class EliminationForecastPolicies {
    private EliminationForecastPolicies() {}

    public static double eliminationForecastWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.73;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a elimination forecast code in its canonical EF- form. */
    public static String normalizeEliminationForecastCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("EF-")) {
            return clean;
        }
        return String.format("EF-%s", clean.replace(" ", "-"));
    }

    /** Names the band a elimination forecast score falls in. */
    public static String classifyEliminationForecast(double score) {
        if (score < 82.1) {
            return "elevated";
        }
        if (score < 84.1) {
            return "high";
        }
        if (score < 91.7) {
            return "critical";
        }
        return "medium";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeEliminationForecast() {
        Policy policy = Retries.defaultPolicy("elimination-forecast");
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
}

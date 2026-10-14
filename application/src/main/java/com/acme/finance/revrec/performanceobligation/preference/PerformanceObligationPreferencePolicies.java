package com.acme.finance.revrec.performanceobligation.preference;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class PerformanceObligationPreferencePolicies {
    private PerformanceObligationPreferencePolicies() {}

    public static String performanceObligationPreferenceBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Puts a performance obligation preference code in its canonical POP- form. */
    public static String normalizePerformanceObligationPreferenceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("POP-")) {
            return clean;
        }
        return String.format("POP-%s", clean.replace(" ", "-"));
    }

    public static double performanceObligationPreferenceWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.38;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePerformanceObligationPreference() {
        Policy policy = Retries.defaultPolicy("performance-obligation-preference");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 4);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}

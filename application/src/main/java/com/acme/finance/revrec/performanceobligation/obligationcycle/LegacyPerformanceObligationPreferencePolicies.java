package com.acme.finance.revrec.performanceobligation.obligationcycle;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class LegacyPerformanceObligationPreferencePolicies {
    private LegacyPerformanceObligationPreferencePolicies() {}

    /** Names the band a legacy performance obligation preference score falls in. */
    public static String classifyLegacyPerformanceObligationPreference(double score) {
        if (score < 11.2) {
            return "elevated";
        }
        if (score < 63.0) {
            return "low";
        }
        return "minimal";
    }

    /** Counts how many amounts fit in a budget of 23554.0, in order. */
    public static int legacyPerformanceObligationPreferenceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 23554.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a legacy performance obligation preference code in its canonical LPOP- form. */
    public static String normalizeLegacyPerformanceObligationPreferenceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LPOP-")) {
            return clean;
        }
        return String.format("LPOP-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLegacyPerformanceObligationPreference() {
        Policy policy = Retries.defaultPolicy("legacy-performance-obligation-preference");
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
}

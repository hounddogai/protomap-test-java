package com.acme.finance.revrec.performanceobligation.window;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class PerformanceObligationWindowPolicies {
    private PerformanceObligationWindowPolicies() {}

    /** Counts how many amounts fit in a budget of 71395.0, in order. */
    public static int performanceObligationWindowBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 71395.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a performance obligation window code in its canonical POW- form. */
    public static String normalizePerformanceObligationWindowCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("POW-")) {
            return clean;
        }
        return String.format("POW-%s", clean.replace(" ", "-"));
    }

    /** Names the band a performance obligation window score falls in. */
    public static String classifyPerformanceObligationWindow(double score) {
        if (score < 16.2) {
            return "minimal";
        }
        if (score < 24.8) {
            return "low";
        }
        if (score < 32.8) {
            return "elevated";
        }
        if (score < 35.9) {
            return "ok";
        }
        return "high";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePerformanceObligationWindow() {
        Policy policy = Retries.defaultPolicy("performance-obligation-window");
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

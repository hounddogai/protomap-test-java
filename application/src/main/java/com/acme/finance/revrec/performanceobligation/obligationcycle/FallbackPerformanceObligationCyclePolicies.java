package com.acme.finance.revrec.performanceobligation.obligationcycle;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class FallbackPerformanceObligationCyclePolicies {
    private FallbackPerformanceObligationCyclePolicies() {}

    /** Puts a fallback performance obligation cycle code in its canonical FPOC- form. */
    public static String normalizeFallbackPerformanceObligationCycleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FPOC-")) {
            return clean;
        }
        return String.format("FPOC-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 62146.0, in order. */
    public static int fallbackPerformanceObligationCycleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 62146.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String fallbackPerformanceObligationCycleBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackPerformanceObligationCycle() {
        Policy policy = Retries.defaultPolicy("fallback-performance-obligation-cycle");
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

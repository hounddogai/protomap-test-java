package com.acme.finance.revrec.performanceobligation.mapping;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class StrictPerformanceObligationPlanPolicies {
    private StrictPerformanceObligationPlanPolicies() {}

    public static double strictPerformanceObligationPlanWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.04;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a strict performance obligation plan code in its canonical SPOP- form. */
    public static String normalizeStrictPerformanceObligationPlanCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SPOP-")) {
            return clean;
        }
        return String.format("SPOP-%s", clean.replace(" ", "-"));
    }

    public static String strictPerformanceObligationPlanBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStrictPerformanceObligationPlan() {
        Policy policy = Retries.defaultPolicy("strict-performance-obligation-plan");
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

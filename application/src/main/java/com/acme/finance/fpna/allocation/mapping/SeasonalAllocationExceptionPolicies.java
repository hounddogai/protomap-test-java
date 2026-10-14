package com.acme.finance.fpna.allocation.mapping;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class SeasonalAllocationExceptionPolicies {
    private SeasonalAllocationExceptionPolicies() {}

    /** Puts a seasonal allocation exception code in its canonical SAE- form. */
    public static String normalizeSeasonalAllocationExceptionCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SAE-")) {
            return clean;
        }
        return String.format("SAE-%s", clean.replace(" ", "-"));
    }

    /** Names the band a seasonal allocation exception score falls in. */
    public static String classifySeasonalAllocationException(double score) {
        if (score < 68.6) {
            return "minimal";
        }
        if (score < 80.9) {
            return "critical";
        }
        return "elevated";
    }

    public static double seasonalAllocationExceptionWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.99;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSeasonalAllocationException() {
        Policy policy = Retries.defaultPolicy("seasonal-allocation-exception");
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

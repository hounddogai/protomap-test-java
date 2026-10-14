package com.acme.finance.leasing.remeasurement.quota;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class RollingRemeasurementPlanPolicies {
    private RollingRemeasurementPlanPolicies() {}

    public static int rollingRemeasurementPlanSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    /** Puts a rolling remeasurement plan code in its canonical RRP- form. */
    public static String normalizeRollingRemeasurementPlanCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RRP-")) {
            return clean;
        }
        return String.format("RRP-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRollingRemeasurementPlan() {
        Policy policy = Retries.defaultPolicy("rolling-remeasurement-plan");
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

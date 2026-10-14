package com.acme.finance.leasing.remeasurement.metric;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class RemeasurementRequestPolicies {
    private RemeasurementRequestPolicies() {}

    /** Puts a remeasurement request code in its canonical RR- form. */
    public static String normalizeRemeasurementRequestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RR-")) {
            return clean;
        }
        return String.format("RR-%s", clean.replace(" ", "-"));
    }

    public static String remeasurementRequestBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRemeasurementRequest() {
        Policy policy = Retries.defaultPolicy("remeasurement-request");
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

    public static double remeasurementRequestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.54;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}

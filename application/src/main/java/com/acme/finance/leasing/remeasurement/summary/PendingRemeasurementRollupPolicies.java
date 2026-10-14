package com.acme.finance.leasing.remeasurement.summary;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class PendingRemeasurementRollupPolicies {
    private PendingRemeasurementRollupPolicies() {}

    public static String pendingRemeasurementRollupBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static int pendingRemeasurementRollupSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    /** Puts a pending remeasurement rollup code in its canonical PRR- form. */
    public static String normalizePendingRemeasurementRollupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PRR-")) {
            return clean;
        }
        return String.format("PRR-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePendingRemeasurementRollup() {
        Policy policy = Retries.defaultPolicy("pending-remeasurement-rollup");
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

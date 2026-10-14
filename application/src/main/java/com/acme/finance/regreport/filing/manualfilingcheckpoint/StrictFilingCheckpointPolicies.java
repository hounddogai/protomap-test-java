package com.acme.finance.regreport.filing.manualfilingcheckpoint;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class StrictFilingCheckpointPolicies {
    private StrictFilingCheckpointPolicies() {}

    public static int strictFilingCheckpointSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    /** Puts a strict filing checkpoint code in its canonical SFC- form. */
    public static String normalizeStrictFilingCheckpointCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SFC-")) {
            return clean;
        }
        return String.format("SFC-%s", clean.replace(" ", "-"));
    }

    public static double strictFilingCheckpointWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.41;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStrictFilingCheckpoint() {
        Policy policy = Retries.defaultPolicy("strict-filing-checkpoint");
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
